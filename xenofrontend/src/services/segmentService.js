import axios from "axios";

const API_URL = "/api/segments";

export const getSegments = () => axios.get(API_URL);
export const saveSegment = (segment) => axios.post(API_URL, segment);
export const previewSegment = (rules) =>
  axios.post(`${API_URL}/preview`, rules);
