CREATE TABLE MaintenanceRequests (
    request_id INT PRIMARY KEY IDENTITY(1,1),
    description VARCHAR(255),
    location VARCHAR(255),
    urgency VARCHAR(50),
    status VARCHAR(50)  -- e.g., 'Pending', 'Resolved'
);
