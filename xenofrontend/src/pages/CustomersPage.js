import { useEffect, useState } from "react";
import { Table, Button, Modal, Form, Input } from "antd";
import { getCustomers, createCustomer } from "../services/customerService";

export default function CustomersPage() {
  const [customers, setCustomers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [form] = Form.useForm();

  const fetchCustomers = () => {
    setLoading(true);
    getCustomers()
      .then(res => setCustomers(res.data))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    fetchCustomers();
  }, []);

  const handleAddCustomer = () => {
    form.validateFields().then(values => {
      createCustomer(values).then(() => {
        fetchCustomers();
        setIsModalOpen(false);
        form.resetFields();
      });
    });
  };

  return (
    <div style={{ padding: "2rem" }}>
      <h2>Customers</h2>
      <Button type="primary" onClick={() => setIsModalOpen(true)}>
        Add Customer
      </Button>

      <Table
        style={{ marginTop: "1rem" }}
        dataSource={customers}
        rowKey="_id"
        loading={loading}
        columns={[
          { title: "Name", dataIndex: "name", key: "name" },
          { title: "Email", dataIndex: "email", key: "email" },
          { title: "Phone", dataIndex: "phone", key: "phone" },
        ]}
      />

      {/* Add Customer Modal */}
      <Modal
        title="Add New Customer"
        open={isModalOpen}
        onOk={handleAddCustomer}
        onCancel={() => setIsModalOpen(false)}
      >
        <Form form={form} layout="vertical">
          <Form.Item name="name" label="Name" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="email" label="Email" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="phone" label="Phone">
            <Input />
          </Form.Item>
        </Form>
      </Modal>
    </div>
  );
}
