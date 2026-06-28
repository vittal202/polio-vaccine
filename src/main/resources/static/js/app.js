// Initialize charts if elements exist
document.addEventListener('DOMContentLoaded', function() {
    
    // Check for dashboard charts
    const weeklyChartCtx = document.getElementById('weeklyChart');
    if (weeklyChartCtx) {
        initWeeklyChart(weeklyChartCtx);
    }

    const coverageChartCtx = document.getElementById('coverageChart');
    if (coverageChartCtx) {
        initCoverageChart(coverageChartCtx);
    }

    // Check for reports chart
    const reportsChartCtx = document.getElementById('reportsChart');
    if (reportsChartCtx) {
        initReportsChart(reportsChartCtx);
    }
});

function initWeeklyChart(ctx) {
    const labels = JSON.parse(ctx.dataset.labels || '[]');
    const data = JSON.parse(ctx.dataset.values || '[]');

    new Chart(ctx, {
        type: 'line',
        data: {
            labels: labels,
            datasets: [{
                label: 'Vaccinations',
                data: data,
                borderColor: '#16A34A',
                backgroundColor: 'rgba(22, 163, 74, 0.1)',
                borderWidth: 2,
                fill: true,
                tension: 0.4
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { display: false }
            },
            scales: {
                y: { beginAtZero: true, grid: { borderDash: [2, 4] } },
                x: { grid: { display: false } }
            }
        }
    });
}

function initCoverageChart(ctx) {
    const labels = JSON.parse(ctx.dataset.labels || '[]');
    const coverage = JSON.parse(ctx.dataset.coverage || '[]');
    const vaccinated = JSON.parse(ctx.dataset.vaccinated || '[]');
    const totals = JSON.parse(ctx.dataset.totals || '[]');

    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [{
                label: 'Coverage %',
                data: coverage,
                backgroundColor: '#2563EB',
                borderRadius: 4
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { display: false },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            let idx = context.dataIndex;
                            return `Coverage: ${context.parsed.y.toFixed(1)}% (${vaccinated[idx]}/${totals[idx]})`;
                        }
                    }
                }
            },
            scales: {
                y: { 
                    beginAtZero: true, 
                    max: 100,
                    ticks: { callback: function(value) { return value + "%" } }
                }
            }
        }
    });
}

function initReportsChart(ctx) {
    const labels = JSON.parse(ctx.dataset.labels || '[]');
    const vaccinated = JSON.parse(ctx.dataset.vaccinated || '[]');
    const unvaccinated = JSON.parse(ctx.dataset.unvaccinated || '[]');

    new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [
                {
                    label: 'Vaccinated',
                    data: vaccinated,
                    backgroundColor: '#16A34A',
                },
                {
                    label: 'Unvaccinated (Pending/Missed)',
                    data: unvaccinated,
                    backgroundColor: '#F59E0B',
                }
            ]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            scales: {
                x: { stacked: true },
                y: { stacked: true, beginAtZero: true }
            }
        }
    });
}
