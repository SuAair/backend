import axios from 'axios'
import router from '@/router'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  timeout: 10000,
  withCredentials: false
})

// 请求拦截器：带上 JWT
api.interceptors.request.use(config => {
  const token = localStorage.getItem('blog_token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// 响应拦截器：统一错误处理
api.interceptors.response.use(
  res => res.data,
  err => {
    if (err.response) {
      const { status, data } = err.response
      if (status === 401) {
        localStorage.removeItem('blog_token')
        router.push('/admin/login')
      }
      return Promise.reject(data || { msg: '请求失败' })
    }
    return Promise.reject({ msg: '网络错误' })
  }
)

// ========== 公开接口 ==========

export const getArticles = (params) =>
  api.get('/articles', { params })

export const getArticle = (id) =>
  api.get(`/articles/${id}`)

export const getHotArticles = (limit = 5) =>
  api.get('/articles/hot', { params: { limit } })

export const likeArticle = (id) =>
  api.post(`/articles/${id}/like`)

export const getSidebar = () =>
  api.get('/sidebar')

export const getCategories = () =>
  api.get('/categories')

export const getTags = () =>
  api.get('/tags')

export const getComments = (articleId) =>
  api.get(`/comments/article/${articleId}`)

export const searchArticles = (keyword) =>
  api.get('/articles/search', { params: { keyword } })

// ========== 认证接口 ==========

export const login = (data) =>
  api.post('/auth/login', data)

export const register = (data) =>
  api.post('/auth/register', data)

export const getCurrentUser = () =>
  api.get('/auth/me')

// ========== 管理接口 ==========

export const adminGetArticles = (params) =>
  api.get('/articles/admin', { params })

export const adminCreateArticle = (data) =>
  api.post('/articles', data)

export const adminUpdateArticle = (id, data) =>
  api.put(`/articles/${id}`, data)

export const adminDeleteArticle = (id) =>
  api.delete(`/articles/${id}`)

export const adminGetComments = () =>
  api.get('/comments/admin')

export const adminDeleteComment = (id) =>
  api.delete(`/comments/${id}`)

export const adminGetCategories = () =>
  api.get('/categories')

export const adminCreateCategory = (data) =>
  api.post('/categories', data)

export const adminUpdateCategory = (id, data) =>
  api.put(`/categories/${id}`, data)

export const adminDeleteCategory = (id) =>
  api.delete(`/categories/${id}`)

export const adminGetTags = () =>
  api.get('/tags')

export const adminCreateTag = (data) =>
  api.post('/tags', data)

export const adminDeleteTag = (id) =>
  api.delete(`/tags/${id}`)

export const adminGetStats = () =>
  api.get('/stats')

// ========== 评论接口 ==========

export const postComment = (data) =>
  api.post('/comments', data)

// ========== 配置接口 ==========
export const getConfig = () =>
  api.get('/config')

export const adminGetConfig = () =>
  api.get('/config/admin')

export const adminUpdateConfig = (key, value) =>
  api.put(`/config/${key}`, { value })

export const adminBatchUpdateConfig = (data) =>
  api.put('/config/batch', data)

export default api
