const form = document.getElementById('registerForm');
const errorMessage = document.getElementById('errorMessage');
form.addEventListener('submit', async (e) => {
    e.preventDefault();
    errorMessage.hidden = true;
    const body = {
        username: form.username.value.trim(),
        email: form.email.value.trim(),
        // 未入力なら空文字ではなくnullを送る
        phoneNumber: form.phoneNumber.value.trim() || null,
        password: form.password.value
    };
    try {
        const res = await fetch('/api/auth/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        if (!res.ok) {
            throw new Error('register failed');
        }
        const data = await res.json();
        localStorage.setItem('token', data.token);
        location.href = '/';
    } catch (err) {
        errorMessage.textContent = '登録に失敗しました。入力内容を確認してください';
        errorMessage.hidden = false;
    }
});