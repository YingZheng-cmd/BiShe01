import request from './request'

export function getPage(path, params) {
  return request.get(`/api/${path}/page`, { params })
}

export function getOne(path, id) {
  return request.get(`/api/${path}/${id}`)
}

export function createOne(path, data) {
  return request.post(`/api/${path}`, data)
}

export function updateOne(path, id, data) {
  return request.put(`/api/${path}/${id}`, data)
}

export function deleteOne(path, id) {
  return request.delete(`/api/${path}/${id}`)
}
