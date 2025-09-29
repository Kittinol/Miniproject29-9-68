function addToCart(button) {
    const container = button.closest('.fruit-box');
    const select = container.querySelector('select');
    const amountText = select.value;
    const image = container.querySelector('img').src;
    const description = container.querySelector('p').textContent;

    // ดึงข้อมูลจากตัวเลือก เช่น "50 ลูก 799 บาท"
    const [amountStr, priceStr] = amountText.split(" ");
    const quantity = parseInt(amountStr); // จำนวนลูก
    const price = parseInt(priceStr);     // ราคา

    // เก็บไว้ใน cart (array)
    const cart = JSON.parse(localStorage.getItem('cart')) || [];

    cart.push({
        name: description,
        quantity: quantity,
        price: price,
        image: image
    });

    localStorage.setItem('cart', JSON.stringify(cart));
    localStorage.setItem('selectedImage', imageURL);

    // ไปหน้า ShoppingCart
    window.location.href = 'ShopingCart.html';
}
