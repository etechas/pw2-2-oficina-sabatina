--Fabio e Ian
CREATE DATABASE oficina_sabatina_db;

use oficina_sabatina_db;

CREATE TABLE oficina_sabatina (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    nome_oficina VARCHAR(80) NOT NULL,
    tutor VARCHAR(80) NOT NULL,
    sala VARCHAR(40) NOT NULL,
    vagas_maximas NUMERIC(6) NOT NULL,
    total_inscritos NUMERIC(6) NOT NULL,
    lotada BIT NOT NULL
);

--Procedures
--1 Inserir dados
create procedure sp_InserirOficina
@NomeOficina varchar(80),
@Tutor varchar(80),
@Sala varchar(40),
@VagasMax numeric(6),
@TotalInscritos numeric(6),
@Lotada bit
as begin
	insert into oficina_sabatina values(@NomeOficina, @Tutor, @Sala, @VagasMax, @TotalInscritos, @Lotada)
end

--2 Atualizar o nome da oficina
create procedure sp_AtualizarNomeOficina
@NovoNomeOficina varchar(80),
@Id bigint
as begin
	update oficina_sabatina set nome_oficina = @NovoNomeOficina where id = @Id
end

--3 Atualizar o nome do tutor
create procedure sp_AtualizarTutor
@NovoTutor varchar(80),
@Id bigint
as begin
	update oficina_sabatina set tutor = @NovoTutor where id = @Id
end

--4 deletar uma oficina
create procedure sp_DeletarOficina
@Id bigint
as begin
	delete from oficina_sabatina where id = @Id;
end

--5 Exibir tudo
create procedure sp_ExibirTudo
as begin
	select * from oficina_sabatina
end

--6 Exibir a qunatidade de oficinas
create procedure sp_ExibirTotalOficinas
as begin
	select count(*) from oficina_sabatina
end

--7 Total de alunos
create procedure sp_TotalInscritos
as begin
	select sum(total_inscritos) from oficina_sabatina
end


--Execs
--7
exec sp_TotalInscritos

--6
exec sp_ExibirTotalOficinas

--5
exec sp_ExibirTudo

--4
exec sp_DeletarOficina @Id = 6;

--3
exec sp_AtualizarTutor
    @NovoTutor = 'Daniela',
    @Id = 6;

--2
exec sp_AtualizarNomeOficina
    @NovoNomeOficina = 'Portugues',
    @Id = 6;


--3
exec sp_InserirOficina
    @NomeOficina = 'Desenvolvimento de Sistemas',
    @Tutor = 'Edson',
    @Sala = 'Sala 8',
    @VagasMax = 40,
    @TotalInscritos = 40,
    @Lotada = 1;
exec sp_InserirOficina
    @NomeOficina = 'Banco de Dados',
    @Tutor = 'Mariom',
    @Sala = 'Sala 8',
    @VagasMax = 40,
    @TotalInscritos = 37,
    @Lotada = 0;
exec sp_InserirOficina
    @NomeOficina = 'Matematica',
    @Tutor = 'Roberto',
    @Sala = 'Sala 12',
    @VagasMax = 40,
    @TotalInscritos = 40,
    @Lotada = 1;

select * from oficina_sabatina






