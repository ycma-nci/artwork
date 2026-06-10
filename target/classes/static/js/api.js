const API_BASE = '/api';

async function request(url, options = {}) {
  const userId = localStorage.getItem('userId');
  const headers = { ...options.headers };
  if (userId) headers['userId'] = userId;
  if (!(options.body instanceof FormData)) {
    headers['Content-Type'] = 'application/json';
  }
  try {
    const res = await fetch(API_BASE + url, { ...options, headers });
    const data = await res.json();
    if (!res.ok) throw new Error(data.message || '请求失败');
    return data;
  } catch (err) {
    if (err.name === 'TypeError') throw new Error('网络异常，请检查后端是否启动');
    throw err;
  }
}

const api = {
  // User
  register(username, password) {
    return request('/users/register', { method: 'POST', body: JSON.stringify({ username, password }) });
  },
  login(username, password) {
    return request('/users/login', { method: 'POST', body: JSON.stringify({ username, password }) });
  },
  getUser(id) {
    return request(`/users/${id}`);
  },

  // Work
  saveWork(title, description, content, publishScope) {
    return request('/works', { method: 'POST', body: JSON.stringify({ title, description, content, publishScope }) });
  },
  deleteWork(workId) {
    return request(`/works/${workId}`, { method: 'DELETE' });
  },
  getMyWorks() {
    return request('/works/my');
  },
  getWork(workId) {
    return request(`/works/${workId}`);
  },
  searchWorks(keyword = '', pageNum = 1, pageSize = 20) {
    const params = new URLSearchParams({ keyword, pageNum, pageSize });
    return request(`/works/search?${params}`);
  },

  // Rating
  rate(workId, score) {
    return request('/ratings', { method: 'POST', body: JSON.stringify({ workId, score }) });
  },
  getAverageRating(workId) {
    return request(`/ratings/average/${workId}`);
  },
  getUserRating(workId, userId) {
    return request(`/ratings/${workId}/${userId}`);
  }
};
