import axios from "axios";

const API_URL = "/api/customers";

export const getCustomers = () => axios.get(API_URL);
export const createCustomer = (customer) => axios.post(API_URL, customer);
