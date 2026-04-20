<<<<<<< HEAD
=======
INDEX.JSP

>>>>>>> 9af6a54 (Week5/6 Assignmney)
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Book Nest</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial;
scroll-behavior:smooth;
}

body{
background:#f4f6f9;
color:#222;
}

header{
display:flex;
justify-content:space-between;
align-items:center;
padding:15px 40px;
background:#1e3d59;
color:white;
position:fixed;
width:100%;
top:0;
z-index:100;
}

.logo{
font-size:20px;
font-weight:bold;
}

nav ul{
display:flex;
list-style:none;
}

nav ul li{
margin-left:20px;
}

nav ul li a{
color:white;
text-decoration:none;
padding:6px 12px;
border-radius:5px;
transition:0.3s;
}

nav ul li a:hover{
background:white;
color:#1e3d59;
}

.hero{
display:flex;
justify-content:space-between;
align-items:center;
padding:140px 80px 80px 80px;
background:#f8f3ea;
min-height:100vh;
}

.hero-left{
width:50%;
}

.hero-left h1{
font-size:48px;
color:#3e2f1c;
margin-bottom:20px;
}

.hero-left span{
color:#8b5e34;
}

.hero-left p{
font-size:18px;
line-height:1.6;
color:#5c4a36;
margin-bottom:30px;
}

.hero-buttons{
display:flex;
gap:20px;
}

.btn-primary{
background:#8b5e34;
color:white;
padding:12px 25px;
text-decoration:none;
border-radius:5px;
}

.btn-secondary{
border:2px solid #8b5e34;
color:#8b5e34;
padding:12px 25px;
text-decoration:none;
border-radius:5px;
}

.hero-right img{
width:420px;
border-radius:15px;
box-shadow:0 10px 30px rgba(0,0,0,0.2);
}

.gallery{
padding:60px 40px;
text-align:center;
}

.genre-title{
margin-top:40px;
margin-bottom:20px;
font-size:26px;
color:#1e3d59;
}

.book-container{
display:grid;
grid-template-columns:repeat(4,1fr);
gap:25px;
width:90%;
margin:auto;
}

.book-card{
background:#f8f3ea;
padding:20px;
border-radius:10px;
box-shadow:0 5px 15px rgba(0,0,0,0.1);
text-align:center;
transition:0.3s;
}

.book-card:hover{
transform:scale(1.05);
}

.book-card img{
width:100%;
height:220px;
object-fit:cover;
border-radius:8px;
}

.book-card button{
background:#8b5e34;
color:white;
border:none;
padding:8px 15px;
margin-top:10px;
cursor:pointer;
border-radius:5px;
}

.services{
padding:60px;
text-align:center;
background:#eef2f5;
}

.service-box{
display:inline-block;
margin:15px;
padding:25px;
background:#3c6382;
color:white;
border-radius:10px;
width:200px;
font-size:18px;
}

.contact{
padding:60px;
text-align:center;
}

.contact form{
display:flex;
flex-direction:column;
align-items:center;
}

.contact input,.contact textarea{
width:320px;
padding:10px;
margin:10px;
border-radius:5px;
border:1px solid #ccc;
}

.contact button{
background:#1e3d59;
color:white;
border:none;
padding:10px 25px;
border-radius:5px;
cursor:pointer;
}

footer{
background:#1e3d59;
color:white;
text-align:center;
padding:20px;
margin-top:40px;
}

</style>

</head>

<body>

<header>

<div class="logo">📚 Book Nest</div>

<nav>
<ul>
<li><a href="#home">Home</a></li>
<li><a href="#gallery">Books</a></li>
<li><a href="#services">Services</a></li>
<li><a href="#contact">Contact</a></li>
<li><a href="register">Register</a></li>
</ul>
</nav>

</header>


<section id="home" class="hero">

<div class="hero-left">

<h1>Welcome to <span>BookNest</span></h1>

<p>
Your cozy digital library where stories,
knowledge, and imagination live together.
Explore our curated collection of bestselling novels.
</p>

<div class="hero-buttons">
<a href="#gallery" class="btn-primary">Explore Collection</a>
<a href="#services" class="btn-secondary">Our Services</a>
</div>

</div>

<div class="hero-right">
<img src="https://i.pinimg.com/1200x/53/43/27/5343279168896aefcec1832c280e7c8f.jpg">
</div>

</section>


<section id="gallery" class="gallery">

<h2>Our Collection</h2>

<h3 class="genre-title">Popular Fiction</h3>

<div class="book-container">

<div class="book-card">
<img src="https://i.pinimg.com/736x/d1/a3/7e/d1a37e6aa4f918bb2d50c8a9e936c90a.jpg">
<h4>It Starts With Us</h4>
<p>$40</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/1200x/1c/a4/9d/1ca49d5c010910174cf2b2e676c9a741.jpg">
<h4>If He Had Been With Me</h4>
<p>$25</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/736x/f4/8c/5b/f48c5b0a92bf3c881d7bccf3d43b18a6.jpg">
<h4>Better Than The Movie</h4>
<p>$35</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/1200x/da/58/8a/da588acd8872158d35d46e2e29476e24.jpg">
<h4>A Thousand Boy Kisses</h4>
<p>$28</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/736x/6a/b9/31/6ab931d6c04b43e9dc8b94f469d1d4a1.jpg">
<h4>The Love Hypothesis</h4>
<p>$30</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/736x/0f/b6/93/0fb693f5cbe44f66c3f5b76087abb503.jpg">
<h4>Twisted Love</h4>
<p>$32</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/736x/6c/4b/09/6c4b09d4a0d4fae96b3c7c96b13e63a5.jpg">
<h4>Verity</h4>
<p>$38</p>
<button>Add to Cart</button>
</div>

<div class="book-card">
<img src="https://i.pinimg.com/736x/9c/0c/11/9c0c11d3e0cb04b44d02d293baff3420.jpg">
<h4>The Silent Patient</h4>
<p>$34</p>
<button>Add to Cart</button>
</div>

</div>

</section>


<section id="services" class="services">

<h2>Our Services</h2>

<div class="service-box">📚 Book Rental</div>
<div class="service-box">💳 Membership</div>
<div class="service-box">🚚 Home Delivery</div>

</section>


<section id="contact" class="contact">

<h2>Contact Us</h2>

<form>

<input type="text" placeholder="Your Name" required>

<input type="email" placeholder="Your Email" required>

<textarea placeholder="Message" rows="4"></textarea>

<button type="submit">Send Message</button>

</form>

</section>


<footer>

<p>© 2026 Book Nest | Designed by Sumi</p>

</footer>

</body>
</html>