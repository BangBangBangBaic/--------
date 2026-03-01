// 资源类型
export type ResourceType = 'BOOK' | 'WEBSITE' | 'BLOG'

// 难度级别
export type DifficultyLevel = 1 | 2 | 3

export const DifficultyLabels: Record<DifficultyLevel, string> = {
  1: '入门',
  2: '进阶',
  3: '高级',
}

export const ResourceTypeLabels: Record<ResourceType, string> = {
  BOOK: '书籍',
  WEBSITE: '网站',
  BLOG: '博客',
}

// 资源基础接口
export interface Resource {
  id: number
  type: ResourceType
  title: string
  author?: string
  coverUrl?: string
  url?: string
  description: string
  category: string
  difficulty: DifficultyLevel
  rating: number
  recommendScore: number
  tags: string[]
  platform?: string
}

// 学习路线步骤
export interface LearningStep {
  order: number
  title: string
  description?: string
  resourceIds: number[]
}

// 学习路线
export interface LearningPath {
  id: number
  name: string
  description: string
  category: string
  steps: LearningStep[]
}

// 推荐请求
export interface RecommendRequest {
  keyword: string
  category?: string
  difficulty?: DifficultyLevel
  resourceTypes?: ResourceType[]
  limit?: number
}

// 推荐响应
export interface RecommendResponse {
  learningPath: LearningPath
  resources: Resource[]
  total: number
}

// 用户收藏
export interface UserFavorite {
  id: number
  resourceId: number
  resourceType: ResourceType
  resource?: Resource
  createdAt: string
}

// 通用 API 响应
export interface ApiResponse<T> {
  code: number
  message: string
  data: T
}

// 分页
export interface PageResult<T> {
  records: T[]
  total: number
  page: number
  size: number
}

// 搜索请求
export interface SearchRequest {
  keyword: string
  type?: ResourceType
  category?: string
  difficulty?: DifficultyLevel
  page?: number
  size?: number
}
