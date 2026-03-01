import { create } from 'zustand'
import type { Resource, LearningPath, RecommendRequest } from '@/types'
import { recommendApi, resourceApi } from '@/services/api'

interface RecommendState {
  // 状态
  loading: boolean
  resources: Resource[]
  learningPath: LearningPath | null
  total: number
  searchKeyword: string
  searchHistory: string[]

  // 操作
  fetchRecommend: (req: RecommendRequest) => Promise<void>
  setSearchKeyword: (keyword: string) => void
  addSearchHistory: (keyword: string) => void
  clearSearchHistory: () => void
  clearResults: () => void
}

export const useRecommendStore = create<RecommendState>((set, get) => ({
  loading: false,
  resources: [],
  learningPath: null,
  total: 0,
  searchKeyword: '',
  searchHistory: JSON.parse(localStorage.getItem('searchHistory') || '[]'),

  fetchRecommend: async (req: RecommendRequest) => {
    set({ loading: true })
    try {
      const res = await recommendApi.getRecommend(req)
      const data = res.data.data
      set({
        resources: data.resources,
        learningPath: data.learningPath,
        total: data.total,
        loading: false,
      })
      get().addSearchHistory(req.keyword)
    } catch {
      set({ loading: false })
    }
  },

  setSearchKeyword: (keyword: string) => set({ searchKeyword: keyword }),

  addSearchHistory: (keyword: string) => {
    const history = get().searchHistory.filter((h) => h !== keyword)
    const newHistory = [keyword, ...history].slice(0, 10)
    localStorage.setItem('searchHistory', JSON.stringify(newHistory))
    set({ searchHistory: newHistory })
  },

  clearSearchHistory: () => {
    localStorage.removeItem('searchHistory')
    set({ searchHistory: [] })
  },

  clearResults: () => set({ resources: [], learningPath: null, total: 0 }),
}))

// 搜索 store
interface SearchState {
  loading: boolean
  results: Resource[]
  total: number
  page: number
  search: (keyword: string, page?: number) => Promise<void>
}

export const useSearchStore = create<SearchState>((set) => ({
  loading: false,
  results: [],
  total: 0,
  page: 1,

  search: async (keyword: string, page = 1) => {
    set({ loading: true })
    try {
      const res = await resourceApi.search({ keyword, page, size: 20 })
      const data = res.data.data
      set({
        results: data.records,
        total: data.total,
        page,
        loading: false,
      })
    } catch {
      set({ loading: false })
    }
  },
}))
