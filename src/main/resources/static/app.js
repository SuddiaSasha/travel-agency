document.addEventListener("DOMContentLoaded", () => {
    fetchTours();
});

function fetchTours() {
    fetch('/api/tours')
        .then(response => {
            if (!response.ok) throw new Error('Помилка завантаження турів');
            return response.json();
        })
        .then(tours => {
            const container = document.getElementById('tours-container');
            container.innerHTML = ''; // Очищуємо контейнер

            if (tours.length === 0) {
                container.innerHTML = '<p>Наразі немає доступних турів.</p>';
                return;
            }

            tours.forEach(tour => {
                const tourElement = document.createElement('div');
                tourElement.className = 'tour-card';
                tourElement.innerHTML = `
                    <h2>${tour.name}</h2>
                    <p><strong>Готель:</strong> ${tour.hotel ? tour.hotel.name : 'Не вказано'} (${tour.hotel ? tour.hotel.stars : 0} ⭐️)</p>
                    <p><strong>Дати:</strong> з ${tour.startdate} по ${tour.enddate}</p>
                    <p class="tour-price">Ціна: ${tour.price} грн</p>
                    <button onclick="bookTour(${tour.tourid})">Забронювати</button>
                `;
                container.appendChild(tourElement);
            });
        })
        .catch(error => {
            console.error(error);
            document.getElementById('tours-container').innerHTML = '<p>Помилка з\'єднання з сервером.</p>';
        });
}

function bookTour(tourId) {
    alert('Функція бронювання для туру ID: ' + tourId + ' буде реалізована наступним кроком!');
}