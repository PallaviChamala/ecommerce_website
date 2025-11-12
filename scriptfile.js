/**
 * 
 */
fetch("http://localhost:8080/api/products")
  .then(res => res.json())
  .then(data => {
    let list = document.getElementById("product-list");
    list.innerHTML = data.map(p => `
      <div class="product">
        <h3>${p.name}</h3>
        <p>${p.description}</p>
        <strong>₹${p.price}</strong>
      </div>
    `).join("");
  });
