document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('introForm');

    form.addEventListener('submit', function(e) {
        e.preventDefault();

        const username = document.getElementById('username').value;
        const userId = document.getElementById('userId').value;

        if (!username.trim()) {
            alert('Пожалуйста, введите ваше имя');
            return;
        }

        // Отправляем данные на сервер
        fetch('/api/start', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                username: username,
                userId: userId || ''
            })
        })
            .then(response => {
                if (response.ok) {
                    // Переходим на страницу чата
                    window.location.href = '/chat';
                } else {
                    alert('Ошибка при сохранении данных');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Произошла ошибка');
            });
    });
});