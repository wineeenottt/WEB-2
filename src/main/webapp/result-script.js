document.addEventListener("DOMContentLoaded", () => {
fetch(`/controller`, {
    method: 'POST',
    body: 'clear'
}).then(r => console.log(r))});
