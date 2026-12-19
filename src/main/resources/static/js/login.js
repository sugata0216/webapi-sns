const form = document.getElementById('loginForm');
const errorMessage = document.getElementById('errorMessage');
form.addEventListener('submit', async (e) => {
    e.preventDefault();
    errorMessage.hidden = true;
    const body = {
        identifier: form.identifier.value.trim(),
        password: form.password.value
    };
    try {
        const res = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        if (!res.ok) {
            throw new Error('login failed');
        }
        const data = await res.json();
        localStorage.setItem('token', data.token);
        location.href = '/';
    } catch (err) {
        errorMessage.textContent = 'ユーザー名またはパスワードが正しくありません';
        errorMessage.hidden = false;
    }
});