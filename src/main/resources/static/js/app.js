const quantity = document.getElementById("quantity");
const price =  document.getElementById("quantity");
const totalBox =  document.getElementById("totalBox");
function calculateTotal(){
	const qty = Number(quantity.value) || 0;
	const pr = Number(price.value) || 0;
	totalBox.innerHTML = `Total : Rs{qty*pr}`;
	
}

quantity.addEventListener("input",calculateTotal);
price.addEventListener("input",calculateTotal);

async function loadOrders(){
	try{
		const response = await fetch("/orders");
		const orders = await response.json();
		renderOrders(orders);
	} catch(error){
		console.log(error);
	}
}

function renderOrders(orders){
	const tableBody = document.getElementById("tableBody");
	tableBody.innerHTML = "";
	orders.forEach(order => {
		tableBody.innerHTML +=
		 `
		 <tr>
		 <td>${order.orderId}</td>
		 <td>${order.customerName}</td>
	     <td>${order.orderDate}</td>
		 <td>${order.status}</td>
		 </tr>
	 
		`;
	});
}

document
   .getElementById("orderForm")
   .addEventListener("submit",async function(e){
	e.preventDefault();
	const order = {
		customerName:
		document.getElementById("customerName").value,
		orderDate: new Date()
		.toISOString()
		.split("T")[0],
		status:
		document.getElementById(
			"status").value,
			items: [
				{
					itemName: "Pizza",
					quanity: Number(quantity.value),
					price:
					Number(price.value)
				}
			]
		
	};
	localStorage.setItem("latestOrder", JSON.stringify(order));
	try{
		await fetch(
			"/orders",
			{
				method: "POST",
				headers:{
					"Content-Type":
					"application/json"
				},
				body:
				JSON.stringify(order)
			}
		);
		document
		.getElementById("order From")
		.reset();
		totalBox.innerHTML =
		"Total : Rs0";
		loadOrders();
	} catch(error){
		console.log(error);
	}
   });
   
   const lastOrder =
   JSON.parse(
	localStorage.getItem("latestOrder"));
   console.log(
	"Last Order:",
	lastOrder
   );
   loadOrders();