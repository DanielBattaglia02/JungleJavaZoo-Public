document.addEventListener('DOMContentLoaded', function () {
    const currentDate = new Date();

    let mese = currentDate.getMonth();
    let anno = currentDate.getFullYear();
    let currentMonth = currentDate.getMonth();
    let currentYear = currentDate.getFullYear();

    const monthAndYear = document.getElementById('month-year');
    const daysContainer = document.getElementById('days');

    monthAndYear.innerHTML = currentMonth + "<br><span style='font-size:18px'>" + currentYear + "</span>";

    const months = [
        'Gennaio', 'Febbraio', 'Marzo', 'Aprile', 'Maggio', 'Giugno',
        'Luglio', 'Agosto', 'Settembre', 'Ottobre', 'Novembre', 'Dicembre'
    ];

    function generateCalendar(month, year) {
        daysContainer.innerHTML = '';

        const firstDay = (new Date(year, month)).getDay();
        const daysInMonth = 32 - new Date(year, month, 32).getDate();

        monthAndYear.innerHTML = months[month] + "<br><span style='font-size:18px'>" + year + "</span>";

        let date = 1;

        for (let i = 0; i < 6; i++)
        {
            const weekRow = document.createElement('ul'); // Create a 'ul' element for each week

            for (let j = 0; j < 7; j++)
            {
                const dayCell = document.createElement('li');

                if (i === 0 && j < (firstDay === 0 ? 6 : firstDay - 1))
                {
                    weekRow.appendChild(dayCell);
                }
                else if (date > daysInMonth)
                {
                    break;
                }
                else
                {
                    dayCell.textContent = date;

                    if (date === currentDate.getDate() && year === anno && month === mese)
                    {
                        dayCell.classList.add('active');
                    }

                    weekRow.appendChild(dayCell);
                    date++;
                }
            }

            daysContainer.appendChild(weekRow); // Add the week row to the days container
        }
    }

    document.getElementById('prev').addEventListener('click', function () {
        currentYear = (currentMonth === 0) ? currentYear - 1 : currentYear;
        currentMonth = (currentMonth === 0) ? 11 : currentMonth - 1;
        generateCalendar(currentMonth, currentYear);
    });

    document.getElementById('next').addEventListener('click', function () {
        currentYear = (currentMonth === 11) ? currentYear + 1 : currentYear;
        currentMonth = (currentMonth === 11) ? 0 : currentMonth + 1;
        generateCalendar(currentMonth, currentYear);
    });

    generateCalendar(currentMonth, currentYear);
});

/*
        <!-- calendario -->
    <div class="calendar-container">
        <div class="month">
            <ul>
                <li class="prev" id="prev">&#10094;</li>
                <li class="next" id="next">&#10095;</li>
                <li id="month-year"></li>
            </ul>
        </div>
        <ul class="weekdays">
            <li>Lun</li>
            <li>Mar</li>
            <li>Mer</li>
            <li>Gio</li>
            <li>Ven</li>
            <li>Sab</li>
            <li>Dom</li>
        </ul>
        <ul class="days" id="days">
            <!-- I giorni verranno generati dinamicamente con JavaScript -->
        </ul>
    </div>
 */