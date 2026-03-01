import request from './request'
import type {
  ApiResponse,
  RecommendRequest,
  RecommendResponse,
  Resource,
  SearchRequest,
  PageResult,
  UserFavorite,
} from '@/types'

// 推荐相关
export const recommendApi = {
  getRecommend: (data: RecommendRequest) =>
    request.post<ApiResponse<RecommendResponse>>('/recommend', data),
  
  getLearningPath: (id: number) =>
    request.get<ApiResponse<RecommendResponse>>(`/recommend/path/${id}`),
}

// 资源相关
export const resourceApi = {
  getDetail: (type: string, id: number) =>
    request.get<ApiResponse<Resource>>(`/resource/${type}/${id}`),
  
  search: (params: SearchRequest) =>
    request.get<ApiResponse<PageResult<Resource>>>('/search', { params }),
}

// 收藏相关
export const favoriteApi = {
  add: (resourceId: number, resourceType: string) =>
    request.post<ApiResponse<null>>('/favorite', { resourceId, resourceType }),
  
  remove: (id: number) =>
    request.delete<ApiResponse<null>>(`/favorite/${id}`),
  
  list: (page = 1, size = 20) =>
    request.get<ApiResponse<PageResult<UserFavorite>>>('/favorite/list', {
      params: { page, size },
    }),
}

// 导出相关
export const exportApi = {
  exportPdf: (data: { resourceIds: number[]; learningPathId?: number }) =>
    request.post('/export/pdf', data, { responseType: 'blob' }),
  
  exportWord: (data: { resourceIds: number[]; learningPathId?: number }) =>
    request.post('/export/word', data, { responseType: 'blob' }),
}
