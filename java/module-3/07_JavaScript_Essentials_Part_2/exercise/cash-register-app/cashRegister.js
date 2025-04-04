import { getProducts } from "./product.js";
import { addSale } from "./sale.js";

function CashRegister() {

    this.allProducts = getProducts();
    this.currentOrder = [];

    this.addProductToOrder = function(id, count) {
        try {
            if (this.allProducts.find(item => item.id === id).inventory < count) {
                return false;
            }
            if (this.currentOrder.every(item => id != item.id)){
                const item = this.allProducts.find(item => id === item.id);
                item.inventory -= Number(count);
                this.currentOrder.push({...item, quantity: Number(count)});
            } else {
                this.currentOrder.find(item => item.id === id).quantity += Number(count);
                this.allProducts.find(item => id === item.id).inventory -= Number(count);
            }
            return true;    
        } catch {
            return false;
        }
        
    }

    this.removeProductFromOrder = function(id) {
        try {
            const indexToDelete = this.currentOrder.findIndex(item => item.id === id);
            this.allProducts.find(item => item.id === id).inventory += Number(this.currentOrder[indexToDelete].quantity);
            this.currentOrder.splice(indexToDelete, 1)
            return true
        } catch {
            return false;
        }
    }
        
    this.calculateTotal = function() {
        let sum = 0;
        for (const item of this.currentOrder) {
            sum  += Number(item.quantity) * Number(item.price);
        }
        return sum;
    }

    this.getOrderSummary = function() {
        return {
            products: this.currentOrder,
            total: this.calculateTotal()
        }
    }

    this.ringUpSale = function(paymentType) {
        addSale(this.currentOrder.forEach(
            item => item = {productId: item.id, quantity: item.quantity, subtotal: item.quantity*item.price}
            ), this.calculateTotal(), paymentType);
        this.currentOrder = [];
    }

};


export { CashRegister };