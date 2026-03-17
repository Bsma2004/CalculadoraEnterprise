<!DOCTYPE html>
<html>
<head>
<title>Calculadora</title>

<style>
body{
background:#1f1f1f;
display:flex;
justify-content:center;
align-items:center;
height:100vh;
font-family:Arial;
}

.calculadora{
background:#2d2d2d;
padding:25px;
border-radius:20px;
box-shadow:0 10px 30px rgba(0,0,0,0.6);
width:300px;
text-align:center;
}

input{
width:90%;
padding:10px;
margin:5px;
font-size:18px;
border-radius:10px;
border:none;
}

.botones{
display:grid;
grid-template-columns:repeat(3,1fr);
gap:10px;
margin-top:10px;
}

button{
height:50px;
font-size:18px;
border:none;
border-radius:10px;
cursor:pointer;
background:#ff9500;
color:white;
}

button:hover{
background:#e08900;
}
</style>
</head>

<body>

<div class="calculadora">

<h2>Calculadora</h2>

<form action="calcular" method="post">

<input type="number" step="any" name="num1" placeholder="Número 1" required>

<input type="number" step="any" name="num2" placeholder="Número 2">

<div class="botones">

<button type="submit" name="operacion" value="sumar">+</button>
<button type="submit" name="operacion" value="restar">-</button>
<button type="submit" name="operacion" value="multiplicar">*</button>
<button type="submit" name="operacion" value="dividir">/</button>
<button type="submit" name="operacion" value="modulo">%</button>
<button type="submit" name="operacion" value="cuadrado">x²</button>

</div>

</form>

</div>

</body>
</html>