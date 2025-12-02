-- Create capacity table (mapped by CapacityEntity)
CREATE TABLE capacity (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(200) NOT NULL
);

-- Create capacity_bootcamp table (mapped by CapacityBootcampEntity)
CREATE TABLE capacity_bootcamp (
    id BIGSERIAL PRIMARY KEY,
    id_capacity BIGINT NOT NULL,
    id_bootcamp BIGINT NOT NULL,
    CONSTRAINT fk_capacity_bootcamp_capacity 
        FOREIGN KEY (id_capacity) REFERENCES capacity(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_capacity_bootcamp_capacity_id ON capacity_bootcamp(id_capacity);
CREATE INDEX idx_capacity_bootcamp_bootcamp_id ON capacity_bootcamp(id_bootcamp);
CREATE INDEX idx_capacity_name ON capacity(name);