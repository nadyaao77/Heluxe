
INSERT INTO treatments (name, description, price, duration)
VALUES (
           'Ansigtsbehandling',
           'En afslappende ansigtsbehandling, der renser og plejer huden.',
           599.00,
           60
       );

INSERT INTO treatments (name, description, price, duration)
VALUES (
           'Afslappende massage',
           'En behagelig massage, der løsner spændinger i kroppen.',
           499.00,
           45
       );

INSERT INTO treatments (name, description, price, duration)
VALUES (
           'Manicure',
           'Pleje af negle og hænder.',
           349.00,
           30
       );

INSERT INTO availability_slots (start_time, end_time, active)
VALUES
    ('2026-12-08 09:00:00', '2026-12-08 10:00:00', TRUE),
    ('2026-12-08 10:00:00', '2026-12-08 11:00:00', TRUE),
    ('2026-12-08 11:00:00', '2026-12-08 12:00:00', TRUE),
    ('2026-12-08 13:00:00', '2026-12-08 14:00:00', TRUE),
    ('2026-12-08 14:00:00', '2026-12-08 15:00:00', TRUE),

    ('2026-12-09 09:00:00', '2026-12-09 10:00:00', TRUE),
    ('2026-12-09 10:00:00', '2026-12-09 11:00:00', TRUE),
    ('2026-12-09 11:00:00', '2026-12-09 12:00:00', TRUE),
    ('2026-12-09 13:00:00', '2026-12-09 14:00:00', TRUE),
    ('2026-12-09 14:00:00', '2026-12-09 15:00:00', TRUE);


INSERT INTO bookings (
    treatment_id,
    customer_name,
    customer_email,
    customer_phone,
    start_time,
    end_time,
    price_at_booking,
    duration_at_booking,
    status,
    cancellation_token
)
VALUES
    (
        1,
        'Anna Jensen',
        'anna@example.com',
        '12345678',
        '2026-12-08 09:00:00',
        '2026-12-08 10:00:00',
        599.00,
        60,
        'CONFIRMED',
        RANDOM_UUID()
    ),
    (
        2,
        'Sofie Nielsen',
        'sofie@example.com',
        '87654321',
        '2026-12-08 10:00:00',
        '2026-12-08 10:45:00',
        499.00,
        45,
        'CONFIRMED',
        RANDOM_UUID()
    );
