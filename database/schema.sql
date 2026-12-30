CREATE TABLE public.plants
(
    id integer NOT NULL GENERATED ALWAYS AS IDENTITY,
    name character varying(100) NOT NULL,
    plant_type character varying(50) NOT NULL,
    height double precision NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT check_plant_height CHECK (height > 0)
);