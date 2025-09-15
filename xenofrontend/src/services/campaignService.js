import axios from "axios";

const API_URL = "/api/campaigns";

export const getCampaigns = () => axios.get(API_URL);
export const createCampaign = (segmentId, name) =>
  axios.post(API_URL, null, { params: { segmentId, name } });
export const getCampaignLogs = (id) => axios.get(`${API_URL}/${id}/logs`);
