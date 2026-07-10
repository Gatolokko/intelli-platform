function consultarApi() {
    fetch('/api/info')
        .then(response => response.text())
        .then(data => {
            document.getElementById('respuesta').innerText = data;
        });

}
console.log("SmartGym cargado correctamente");