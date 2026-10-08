
    create table Esame (
        id bigint not null,
        crediti integer not null,
        dataRegistrazione date,
        insegnamento varchar(255),
        lode boolean not null,
        voto integer not null,
        studente_id bigint,
        primary key (id)
    );

    create table hibernate_sequences (
        sequence_name varchar(255) not null,
        next_val bigint,
        primary key (sequence_name)
    );

    create table Studente (
        id bigint not null,
        annoIscrizione integer not null,
        cognome varchar(255),
        matricola integer unique,
        nome varchar(255),
        primary key (id)
    );

    create table Utente (
        id bigint not null,
        cognome varchar(255),
        email varchar(255) unique,
        nome varchar(255),
        password varchar(255),
        ruolo varchar(255) check (ruolo in ('ADMIN','OPERATORE')),
        primary key (id)
    );

    alter table if exists Esame 
       add constraint FK45hllqrt7acnsiuo4vnaxj4ji 
       foreign key (studente_id) 
       references Studente;
