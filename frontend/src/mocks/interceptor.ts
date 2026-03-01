/**
 * Mock API 拦截器
 * 在后端 API 未就绪时提供模拟数据，使前端可以独立运行和开发
 */
import type { AxiosInstance, InternalAxiosRequestConfig, AxiosResponse } from 'axios'
import { mockResources, mockLearningPath } from './data'
import type { Resource } from '@/types'

function delay(ms: number) {
  return new Promise((resolve) => setTimeout(resolve, ms))
}

function makeResponse<T>(data: T): AxiosResponse<{ code: number; message: string; data: T }> {
  return {
    data: { code: 200, message: 'success', data },
    status: 200,
    statusText: 'OK',
    headers: {},
    config: {} as InternalAxiosRequestConfig,
  }
}

// 收藏列表（内存）
const favorites: Array<{
  id: number
  resourceId: number
  resourceType: string
  resource: Resource | undefined
  createdAt: string
}> = []
let favIdCounter = 1

export function setupMockInterceptor(instance: AxiosInstance) {
  instance.interceptors.request.use(async (config) => {
    const url = config.url || ''
    const method = config.method?.toLowerCase() || 'get'

    // 模拟网络延迟
    await delay(300 + Math.random() * 500)

    // POST /recommend
    if (url === '/recommend' && method === 'post') {
      const body = typeof config.data === 'string' ? JSON.parse(config.data) : config.data
      const keyword = (body?.keyword || '').toLowerCase()

      const filtered = mockResources.filter(
        (r) =>
          r.title.toLowerCase().includes(keyword) ||
          r.description.toLowerCase().includes(keyword) ||
          r.tags.some((t) => t.toLowerCase().includes(keyword)) ||
          r.category.toLowerCase().includes(keyword)
      )

      const result = filtered.length > 0 ? filtered : mockResources

      const response = makeResponse({
        learningPath: mockLearningPath,
        resources: result,
        total: result.length,
      })

      config.adapter = () => Promise.resolve(response)
      return config
    }

    // GET /search
    if (url.startsWith('/search') && method === 'get') {
      const keyword = (config.params?.keyword || '').toLowerCase()
      const filtered = mockResources.filter(
        (r) =>
          r.title.toLowerCase().includes(keyword) ||
          r.tags.some((t) => t.toLowerCase().includes(keyword))
      )

      const response = makeResponse({
        records: filtered.length > 0 ? filtered : mockResources,
        total: filtered.length > 0 ? filtered.length : mockResources.length,
        page: 1,
        size: 20,
      })

      config.adapter = () => Promise.resolve(response)
      return config
    }

    // GET /resource/:type/:id
    if (url.match(/\/resource\/\w+\/\d+/) && method === 'get') {
      const id = Number(url.split('/').pop())
      const resource = mockResources.find((r) => r.id === id)

      if (resource) {
        config.adapter = () => Promise.resolve(makeResponse(resource))
      }
      return config
    }

    // POST /favorite
    if (url === '/favorite' && method === 'post') {
      const body = typeof config.data === 'string' ? JSON.parse(config.data) : config.data
      const fav = {
        id: favIdCounter++,
        resourceId: body.resourceId,
        resourceType: body.resourceType,
        resource: mockResources.find((r) => r.id === body.resourceId),
        createdAt: new Date().toISOString(),
      }
      favorites.push(fav)
      config.adapter = () => Promise.resolve(makeResponse(null))
      return config
    }

    // DELETE /favorite/:id
    if (url.match(/\/favorite\/\d+/) && method === 'delete') {
      const id = Number(url.split('/').pop())
      const index = favorites.findIndex((f) => f.id === id)
      if (index >= 0) favorites.splice(index, 1)
      config.adapter = () => Promise.resolve(makeResponse(null))
      return config
    }

    // GET /favorite/list
    if (url.startsWith('/favorite/list') && method === 'get') {
      const response = makeResponse({
        records: [...favorites],
        total: favorites.length,
        page: 1,
        size: 20,
      })
      config.adapter = () => Promise.resolve(response)
      return config
    }

    // 默认方式通过
    return config
  })
}
