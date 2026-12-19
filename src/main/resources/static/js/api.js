async function apiFetch(url, options = {}) {
    const token = localStorage.getItem('token');
    if (!token) {
        location.href = '/login.html';
        return;
    }
    const res = await fetch(url, {
        ...options,
        headers: { ...(options.headers || {}), 'Authorization': `Bearer ${token}` }
    });
    if (res.status === 401) {
        localStorage.removeItem('token');
        location.href = '/login.html';
        return;
    }
    return res;
}