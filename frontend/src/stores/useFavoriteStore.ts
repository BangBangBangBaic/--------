import { create } from 'zustand'
import type { UserFavorite, Resource } from '@/types'
import { favoriteApi } from '@/services/api'

interface FavoriteState {
  favorites: UserFavorite[]
  favoriteIds: Set<string> // "type-id" format
  loading: boolean
  total: number
  
  fetchFavorites: (page?: number) => Promise<void>
  addFavorite: (resource: Resource) => Promise<void>
  removeFavorite: (id: number, resourceType: string, resourceId: number) => Promise<void>
  isFavorited: (type: string, id: number) => boolean
}

export const useFavoriteStore = create<FavoriteState>((set, get) => ({
  favorites: [],
  favoriteIds: new Set(),
  loading: false,
  total: 0,

  fetchFavorites: async (page = 1) => {
    set({ loading: true })
    try {
      const res = await favoriteApi.list(page)
      const data = res.data.data
      const ids = new Set(data.records.map((f) => `${f.resourceType}-${f.resourceId}`))
      set({
        favorites: data.records,
        favoriteIds: ids,
        total: data.total,
        loading: false,
      })
    } catch {
      set({ loading: false })
    }
  },

  addFavorite: async (resource: Resource) => {
    try {
      await favoriteApi.add(resource.id, resource.type)
      const key = `${resource.type}-${resource.id}`
      set((state) => ({
        favoriteIds: new Set([...state.favoriteIds, key]),
      }))
    } catch (e) {
      console.error('收藏失败', e)
    }
  },

  removeFavorite: async (id: number, resourceType: string, resourceId: number) => {
    try {
      await favoriteApi.remove(id)
      const key = `${resourceType}-${resourceId}`
      set((state) => {
        const newIds = new Set(state.favoriteIds)
        newIds.delete(key)
        return {
          favoriteIds: newIds,
          favorites: state.favorites.filter((f) => f.id !== id),
        }
      })
    } catch (e) {
      console.error('取消收藏失败', e)
    }
  },

  isFavorited: (type: string, id: number) => {
    return get().favoriteIds.has(`${type}-${id}`)
  },
}))
