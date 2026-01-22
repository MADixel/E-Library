--
-- PostgreSQL database dump
--

\restrict K9biS86PiVDRRvVeabk6cBAL1up5pKslN7hbHybHL39lH4kNifl9e0s8YnWA0lD

-- Dumped from database version 18.0
-- Dumped by pg_dump version 18.0

-- Started on 2026-01-22 14:12:57

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 4 (class 2615 OID 2200)
-- Name: public; Type: SCHEMA; Schema: -; Owner: pg_database_owner
--

CREATE SCHEMA public;


ALTER SCHEMA public OWNER TO pg_database_owner;

--
-- TOC entry 4948 (class 0 OID 0)
-- Dependencies: 4
-- Name: SCHEMA public; Type: COMMENT; Schema: -; Owner: pg_database_owner
--

COMMENT ON SCHEMA public IS 'standard public schema';


SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 222 (class 1259 OID 16577)
-- Name: Age_limit; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Age_limit" (
    limit_value character varying(3) CONSTRAINT "Age_limit_limit_not_null" NOT NULL,
    agelimit_id uuid NOT NULL
);


ALTER TABLE public."Age_limit" OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16550)
-- Name: Book; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Book" (
    author character varying(50) NOT NULL,
    title character varying(50) NOT NULL,
    publisher character varying(50) NOT NULL,
    content_path "char",
    book_id uuid NOT NULL,
    agelimit_id uuid
);


ALTER TABLE public."Book" OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16589)
-- Name: Book_genre; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Book_genre" (
    genre_id uuid,
    book_id uuid
);


ALTER TABLE public."Book_genre" OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16570)
-- Name: Genre; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Genre" (
    genre character varying(50) CONSTRAINT genre_genre_not_null NOT NULL,
    genre_id uuid NOT NULL
);


ALTER TABLE public."Genre" OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 16560)
-- Name: Reader; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Reader" (
    login character varying(50) CONSTRAINT reader_login_not_null NOT NULL,
    first_name character varying(50) CONSTRAINT reader_first_name_not_null NOT NULL,
    second_name character varying(50),
    third_name character varying(50) NOT NULL,
    "e-mail" character varying(50) CONSTRAINT "reader_e-mail_not_null" NOT NULL,
    hash integer
);


ALTER TABLE public."Reader" OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 16584)
-- Name: Reader_book; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public."Reader_book" (
    login character varying(50) NOT NULL,
    bookmark smallint,
    book_id uuid NOT NULL
);


ALTER TABLE public."Reader_book" OWNER TO postgres;

--
-- TOC entry 4940 (class 0 OID 16577)
-- Dependencies: 222
-- Data for Name: Age_limit; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Age_limit" (limit_value, agelimit_id) FROM stdin;
\.


--
-- TOC entry 4937 (class 0 OID 16550)
-- Dependencies: 219
-- Data for Name: Book; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Book" (author, title, publisher, content_path, book_id, agelimit_id) FROM stdin;
\.


--
-- TOC entry 4942 (class 0 OID 16589)
-- Dependencies: 224
-- Data for Name: Book_genre; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Book_genre" (genre_id, book_id) FROM stdin;
\.


--
-- TOC entry 4939 (class 0 OID 16570)
-- Dependencies: 221
-- Data for Name: Genre; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Genre" (genre, genre_id) FROM stdin;
\.


--
-- TOC entry 4938 (class 0 OID 16560)
-- Dependencies: 220
-- Data for Name: Reader; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Reader" (login, first_name, second_name, third_name, "e-mail", hash) FROM stdin;
\.


--
-- TOC entry 4941 (class 0 OID 16584)
-- Dependencies: 223
-- Data for Name: Reader_book; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public."Reader_book" (login, bookmark, book_id) FROM stdin;
\.


--
-- TOC entry 4775 (class 2606 OID 16637)
-- Name: Book Book_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Book"
    ADD CONSTRAINT "Book_key" PRIMARY KEY (book_id);


--
-- TOC entry 4782 (class 2606 OID 16640)
-- Name: Age_limit agelimit_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Age_limit"
    ADD CONSTRAINT agelimit_key PRIMARY KEY (agelimit_id);


--
-- TOC entry 4780 (class 2606 OID 16649)
-- Name: Genre genre_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Genre"
    ADD CONSTRAINT genre_pkey PRIMARY KEY (genre_id);


--
-- TOC entry 4778 (class 2606 OID 16569)
-- Name: Reader reader_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Reader"
    ADD CONSTRAINT reader_pkey PRIMARY KEY (login);


--
-- TOC entry 4776 (class 1259 OID 16646)
-- Name: fki_agelimit_fkey; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX fki_agelimit_fkey ON public."Book" USING btree (agelimit_id);


--
-- TOC entry 4783 (class 1259 OID 16661)
-- Name: fki_book_fkey; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX fki_book_fkey ON public."Book_genre" USING btree (book_id);


--
-- TOC entry 4784 (class 1259 OID 16655)
-- Name: fki_genre_fkey; Type: INDEX; Schema: public; Owner: postgres
--

CREATE INDEX fki_genre_fkey ON public."Book_genre" USING btree (genre_id);


--
-- TOC entry 4785 (class 2606 OID 16641)
-- Name: Book agelimit_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Book"
    ADD CONSTRAINT agelimit_fkey FOREIGN KEY (agelimit_id) REFERENCES public."Age_limit"(agelimit_id) NOT VALID;


--
-- TOC entry 4788 (class 2606 OID 16656)
-- Name: Book_genre book_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Book_genre"
    ADD CONSTRAINT book_fkey FOREIGN KEY (book_id) REFERENCES public."Book"(book_id) NOT VALID;


--
-- TOC entry 4786 (class 2606 OID 16663)
-- Name: Reader_book book_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Reader_book"
    ADD CONSTRAINT book_fkey FOREIGN KEY (book_id) REFERENCES public."Book"(book_id) NOT VALID;


--
-- TOC entry 4789 (class 2606 OID 16650)
-- Name: Book_genre genre_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Book_genre"
    ADD CONSTRAINT genre_fkey FOREIGN KEY (genre_id) REFERENCES public."Genre"(genre_id) NOT VALID;


--
-- TOC entry 4787 (class 2606 OID 16614)
-- Name: Reader_book login_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public."Reader_book"
    ADD CONSTRAINT login_fkey FOREIGN KEY (login) REFERENCES public."Reader"(login) NOT VALID;


-- Completed on 2026-01-22 14:12:57

--
-- PostgreSQL database dump complete
--

\unrestrict K9biS86PiVDRRvVeabk6cBAL1up5pKslN7hbHybHL39lH4kNifl9e0s8YnWA0lD

