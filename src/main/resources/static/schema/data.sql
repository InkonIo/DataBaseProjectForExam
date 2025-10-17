-- Inserts for the "users" table
INSERT INTO users (id, fio, date_of_birth, address, bank_card_number, bar_code, password, phone_number, email, iin, is_male, is_resident, created_time, updated_time)
VALUES
(1, 'Sadyrov Nikita Alekseevich', '2005-03-15', 'Almaty, ul. Abaya 123', '4405123456789012', 'BAR001', 'pass123', '87084056959', '2316019@uib.kz', '0503151234567', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Smail Selim Abdugiyasovich', '2005-07-22', 'Almaty, ul. Pushkina 45', '4405234567890123', 'BAR002', 'pass123', '87478644522', '2319842@uib.kz', '0507221234568', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Chistova Natalya Andreevna', '2005-11-08', 'Almaty, pr. Respubliki 78', '4405345678901234', 'BAR003', 'pass123', '87052034094', '2310723@uib.kz', '0511081234569', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Kurbanov Begzat Rinatovich', '2005-01-30', 'Almaty, ul. Gogolya 56', '4405456789012345', 'BAR004', 'pass123', '87084960607', '2318425@uib.kz', '0501301234570', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'Eyubov Alim Ruslanovich', '2005-09-14', 'Almaty, ul. Auezova 90', '4405567890123456', 'BAR005', 'pass123', '87087634112', '2319757@uib.kz', '0509141234571', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'Balagazov Emir Berikovich', '2005-05-19', 'Almaty, ul. Turgeneva 34', '4405678901234567', 'BAR006', 'pass123', '+7(777)022-94-23', '2315967@uib.kz', '0505191234572', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'Amanzholov Didar Maratuly', '2005-02-28', 'Almaty, ul. Dosten 67', '4405789012345678', 'BAR007', 'pass123', '+7 747 434 14 67', '2316842@uib.kz', '0502281234573', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, 'Kim Danil Aleksandrovich', '2005-08-11', 'Almaty, ul. Muratbaeva 23', '4405890123456789', 'BAR008', 'pass123', '87777344718', '2317385@uib.kz', '0508111234574', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'Ermakova Saltanat Ivanovna', '2005-12-03', 'Almaty, ul. Tolstoya 11', '4405901234567890', 'BAR009', 'pass123', '87057736165', '2318946@uib.kz', '0512031234575', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'Kainazar Abdurauf Serikuly', '2005-04-25', 'Almaty, ul. Zhambyla 88', '4406012345678901', 'BAR010', 'pass123', '87076525765', '2312741@uib.kz', '0504251234576', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, 'Sovetov Tamirlan Bauyrzhanovich', '2005-06-17', 'Almaty, ul. Markhaba 52', '4406123456789012', 'BAR011', 'pass123', '87718654944', '2310430@uib.kz', '0506171234577', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, 'Ushkov Andrey Alekseevich', '2005-10-09', 'Almaty, ul. Nurzhanova 41', '4406234567890123', 'BAR012', 'pass123', '87770163435', '2315395@uib.kz', '0510091234578', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(13, 'Shipulin Aleksey Pavlovich', '2005-03-21', 'Almaty, ul. Kasimova 29', '4406345678901234', 'BAR013', 'pass123', '87719818677', '2319031@uib.kz', '0503211234579', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(14, 'Nurmuhamedov Amir Alymzhanovich', '2005-07-05', 'Almaty, ul. Sayin 75', '4406456789012345', 'BAR014', 'pass123', '87075000969', '2319737@uib.kz', '0507051234580', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(15, 'Umurzakova Dianna Rinatovna', '2005-09-29', 'Almaty, ul. Baytursynova 61', '4406567890123456', 'BAR015', 'pass123', '87752222276', '2414715@uib.kz', '0509291234581', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(16, 'Nurbekov Alikhan', '2005-02-14', 'Almaty, ul. Kosshygulova 38', '4406678901234567', 'BAR016', 'pass123', '87787793300', '2317554@uib.kz', '0502141234582', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(17, 'Kurmangaliyev Zhandos Bakhtiyarovich', '2005-11-12', 'Almaty, ul. Satpayeva 84', '4406789012345678', 'BAR017', 'pass123', '87477448412', '2314293@uib.kz', '0511121234583', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(18, 'Dolbnya Roman Andreevich', '2005-01-07', 'Almaty, ul. Makatayeva 17', '4406890123456789', 'BAR018', 'pass123', '87474805660', '2416961@uib.kz', '0501071234584', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(19, 'Nurgazina Dilnaz Muratovna', '2005-08-23', 'Almaty, ul. Zhibek-Zholy 99', '4406901234567890', 'BAR019', 'pass123', '87785333005', '2318095@uib.kz', '0508231234585', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(20, 'Tleubaev Dinmukhammed Toleukhanovich', '2005-05-31', 'Almaty, ul. Abdullina 71', '4407012345678901', 'BAR020', 'pass123', '87711029473', '2312800@uib.kz', '0505311234586', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(21, 'Tompakova Nazgul Meirkhanovna', '1985-06-10', 'Almaty, ul. Moldagaliyeva 15', '4407123456789012', 'BAR021', 'pass123', '+77000000001', 'tompakova@uib.kz', '8506101111111', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(22, 'Shvydko Aleksey Aleksandrovich', '1980-03-15', 'Almaty, ul. Konaeva 33', '4407234567890123', 'BAR022', 'pass123', '+77000000002', 'shvydko@uib.kz', '8003151111112', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(23, 'Zhunusbekov Estay Birgebaevich', '1987-11-22', 'Almaty, ul. Shvetsova 47', '4407345678901234', 'BAR023', 'pass123', '+77000000003', 'zhunusbekov@uib.kz', '8711221111113', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(24, 'Amankeldi Zhuldyz Zhaparkyzy', '1988-08-05', 'Almaty, ul. Aitbayeva 59', '4407456789012345', 'BAR024', 'pass123', '+77000000004', 'amangeldi@uib.kz', '8808051111114', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(25, 'Abenov Zhansultan Kanatbekuly', '1983-12-18', 'Almaty, ul. Zhetysu 82', '4407567890123456', 'BAR025', 'pass123', '+77000000005', 'abenov@uib.kz', '8312181111115', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(26, 'Maulenov Elzhan Serikuly', '1986-04-27', 'Almaty, ul. Omarova 26', '4407678901234567', 'BAR026', 'pass123', '+77000000006', 'maulenov@uib.kz', '8604271111116', 'Y', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(27, 'Alimbaeva Bagila Kenesovna', '1989-09-14', 'Almaty, ul. Tayzhanbayeva 93', '4407789012345678', 'BAR027', 'pass123', '+77000000007', 'alimbaeva@uib.kz', '8909141111117', 'N', 'Y', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "departments" table
INSERT INTO departments (id, code, name, created_time, updated_time)
VALUES
(1, 'IT', 'Informatsionnye Tekhnologii', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'HUM', 'Gumanitarnye Nauki', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'LANG', 'Inostrannye Yazyki', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "teachers" table
INSERT INTO teachers (id, department_id, user_id, salary, is_full_time, degree, studying_started_time)
VALUES
(1, 1, 21, 500000.00, true, 'PhD', '2015-09-01'),
(2, 2, 22, 450000.00, true, 'PhD', '2010-09-01'),
(3, 2, 23, 450000.00, true, 'Master', '2018-09-01'),
(4, 3, 24, 400000.00, true, 'Master', '2017-09-01'),
(5, 1, 25, 520000.00, true, 'PhD', '2016-09-01'),
(6, 1, 26, 480000.00, true, 'Master', '2019-09-01'),
(7, 1, 27, 500000.00, true, 'PhD', '2014-09-01');

-- Inserts for the "specialities" table
INSERT INTO specialities (id, code, name, department_id, created_time, updated_time)
VALUES
(1, 'CS', 'Kompyuternye Nauki', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'PHIL', 'Filosofiya', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'FL', 'Inostrannye Yazyki', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "groups" table
INSERT INTO groups (id, speciality_id, lang, started_time, finished_time, created_time, updated_time)
VALUES
(1, 1, 'Russkiy', '2023-09-01', '2027-06-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "students" table
INSERT INTO students (id, user_id, group_id, has_grant, education_started_time)
VALUES
(1, 1, 1, false, '2023-09-01'),
(2, 2, 1, true, '2023-09-01'),
(3, 3, 1, false, '2023-09-01'),
(4, 4, 1, true, '2023-09-01'),
(5, 5, 1, false, '2023-09-01'),
(6, 6, 1, true, '2023-09-01'),
(7, 7, 1, false, '2023-09-01'),
(8, 8, 1, true, '2023-09-01'),
(9, 9, 1, false, '2023-09-01'),
(10, 10, 1, true, '2023-09-01'),
(11, 11, 1, false, '2023-09-01'),
(12, 12, 1, true, '2023-09-01'),
(13, 13, 1, false, '2023-09-01'),
(14, 14, 1, true, '2023-09-01'),
(15, 15, 1, false, '2023-09-01'),
(16, 16, 1, true, '2023-09-01'),
(17, 17, 1, false, '2023-09-01'),
(18, 18, 1, true, '2023-09-01'),
(19, 19, 1, false, '2023-09-01'),
(20, 20, 1, true, '2023-09-01');

-- Inserts for the "courses" table
INSERT INTO courses (id, group_id, started_time, finished_time, created_time, updated_time)
VALUES
(1, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 1, '2025-09-01', '2026-01-31', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "lections" table
INSERT INTO lections (id, title, description, file, created_time, updated_time)
VALUES
(1, 'Vvedenie v Programmirovanie', 'Osnovnye kontseptsii programmirovaniya', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Inzhenernye Materialy', 'Svoystva materialov, ispolzuemykh v inzhenerii', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 'Osnovy Algebry', 'Osnovnye ponyatiya algebry', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'Nyutonovskaya Mekhanika', 'Vvedenie v klassicheskuyu mekhaniku', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'Kletochnaya Biologiya', 'Osnovy kletochnoy biologii', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'Khimicheskaya Svyaz', 'Teorii i kontseptsii khimicheskoy svyazi', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'Osnovy Ekonomiki', 'Osnovnye printsipy ekonomiki', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(8, 'Psikhologicheskie Teorii', 'Obzor osnovnykh psikhologicheskikh teoriy', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'Istoriya Iskusstva', 'Obzor istorii iskusstva ot drevnosti do sovremennosti', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'Vsemirnaya Istoriya', 'Obzor osnovnykh sobytiy mirovoy istorii', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "task" table
INSERT INTO task (id, course_id, type, title, description, file, started_time, expired_time, created_time, updated_time)
VALUES
(1, 1, 'Programmirovanie', 'Zadanie 1', 'Napisat programmu dlya rascheta faktoriala', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 2, 'Inzheneriya', 'Proekt po Dizaynu', 'Sozdat prototip novogo produkta', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 3, 'Matematika', 'Zadachnik 1', 'Reshit zadachi po algebre', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 4, 'Fizika', 'Otchet o Eksperimente', 'Otchet po fizicheskomu eksperimentu', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 5, 'Biologiya', 'Nauchnaya Statya', 'Napisat statyu po kletochnoy biologii', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 6, 'Khimiya', 'Laboratornyy Otchet', 'Otchet po laboratornoy rabote po khimii', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 7, 'Biznes', 'Keys-Stadi', 'Proanalizirovat keys-stadi po biznesu', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Inserts for the "task_answer" table
INSERT INTO task_answer (id, task_id, type, title, description, file, started_time, expired_time, created_time, updated_time)
VALUES
(1, 1, 'Programmirovanie', 'Reshenie dlya Zadaniya 1', 'Realizovana programma dlya rascheta faktoriala', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 2, 'Inzheneriya', 'Dizayn Prototipa', 'Chertezhi v CAD i 3D-model prototipa', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 3, 'Matematika', 'Reshenie dlya Zadachnika 1', 'Resheniya zadach po algebre', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 4, 'Fizika', 'Rezultaty Eksperimenta', 'Rezultaty i analiz fizicheskogo eksperimenta', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 5, 'Biologiya', 'Nauchnaya Statya', 'Gotovaya nauchnaya statya po kletochnoy biologii', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 6, 'Khimiya', 'Laboratornyy Otchet', 'Gotovyy laboratornyy otchet po khimicheskomu eksperimentu', null, '2025-08-10', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 7, 'Biznes', 'Analiz Keys-Stadi', 'Analiz keys-stadi po biznesu', null, '2025-09-10', '2025-09-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);