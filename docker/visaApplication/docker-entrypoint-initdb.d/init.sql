CREATE TABLE ADDRESS (
    id BIGINT AUTO_INCREMENT,
    country varchar(255) not null,
    city varchar(255) not null,
    post_code varchar(255) not null,
    address varchar(255) not null,
    phone_number varchar(255) not null,
    CONSTRAINT pk_address PRIMARY KEY (id)
) engine=InnoDB;

CREATE TABLE APPLICANT (
    id BIGINT AUTO_INCREMENT,
    full_name varchar(255) NOT NULL,
    date_of_birth datetime(6) NOT NULL,
    nationality varchar(255) NOT NULL,
    address_id BIGINT,
    CONSTRAINT pk_applicant PRIMARY KEY (id),
    CONSTRAINT fk_address FOREIGN KEY (address_id) REFERENCES ADDRESS (id)
) engine=InnoDB;

CREATE TABLE PASSPORT (
    number varchar(255) not null,
    expiration_date date not null,
    country varchar(255) not null,
    CONSTRAINT pk_passport PRIMARY KEY (number)
) engine=InnoDB;

CREATE TABLE PAYMENT (
    id BIGINT AUTO_INCREMENT,
    charged_amount decimal(38,2) not null,
    valid bit not null,
    PRIMARY KEY (id)
) engine=InnoDB;

CREATE TABLE VISA_APPLICATION (
    id BIGINT AUTO_INCREMENT,
    applicant_id BIGINT,
    passport_number varchar(255),
    application_date date not null,
    intended_arrival_date date not null,
    type varchar(255) not null,
    status varchar(255) not null,
    country varchar(255) not null,
    payment_id BIGINT,
    CONSTRAINT fk_applicant FOREIGN KEY (applicant_id) REFERENCES APPLICANT (id),
    CONSTRAINT fk_passport FOREIGN KEY (passport_number) REFERENCES PASSPORT (number),
    CONSTRAINT fk_payment FOREIGN KEY (payment_id) REFERENCES PAYMENT (id),
    CONSTRAINT pk_visa_application PRIMARY KEY (id)
) engine=InnoDB;

INSERT INTO ADDRESS (country, city, post_code, address, phone_number)
VALUES
    ('xxx', 'xxx', 'xxx', 'xxx', 'xxx'),
    ('yyy', 'yyy', 'yyy', 'yyy', 'yyy'),
    ('zzz', 'zzz', 'zzz', 'zzz', 'zzz');

INSERT INTO APPLICANT (full_name, date_of_birth, nationality, address_id)
VALUES
    ('xxx', '2025-03-10 08:44:00', 'xxx', 1),
    ('yyy', '2025-03-10 08:34:00', 'yyy', 2),
    ('zzz', '2025-03-10 08:24:00', 'zzz', 3);

INSERT INTO PASSPORT (number, expiration_date, country)
VALUES
    ('XXX123', '2026-03-11', 'IGNATIA'),
    ('YYY123', '2025-03-10', 'AQUATERRA');

INSERT INTO PAYMENT (charged_amount, valid)
values
    (5000, true),
    (10000, false);