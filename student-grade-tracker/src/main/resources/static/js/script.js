document.addEventListener("DOMContentLoaded", function() {
    // Initialize any toasts
    var toastElList = [].slice.call(document.querySelectorAll('.toast'));
    var toastList = toastElList.map(function (toastEl) {
        return new bootstrap.Toast(toastEl, {
            autohide: true,
            delay: 4000
        });
    });
    
    // Smooth appearance of table rows
    var tableRows = document.querySelectorAll('tbody tr');
    tableRows.forEach(function(row, index) {
        row.style.animation = `fadeIn 0.3s ease-out ${index * 0.05}s both`;
    });
});

function confirmDelete(name) {
    return confirm("Are you sure you want to delete '" + name + "'? This action cannot be undone.");
}
