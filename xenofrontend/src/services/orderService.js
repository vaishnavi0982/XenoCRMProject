import axios from "axios";

const API_URL = "/api/orders";

export const getOrders = () => axios.get(API_URL);
export const createOrder = (order) => axios.post(API_URL, order);
export const getOrdersByCustomer = (customerId) =>
  axios.get(`${API_URL}/customer/${customerId}`);
