DROP TABLE IF EXISTS pokemon;
CREATE TABLE pokemon (
    id INT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    tipo1 VARCHAR(20) NOT NULL,
    tipo2 VARCHAR(20),
    nivel_evolucao INT NOT NULL,
    ataque1 VARCHAR(50) NOT NULL,
    ataque2 VARCHAR(50) NOT NULL,
    ataque3 VARCHAR(50) NOT NULL,
    ataque4 VARCHAR(50) NOT NULL
);

INSERT INTO pokemon (id, nome, tipo1, tipo2, nivel_evolucao, ataque1, ataque2, ataque3, ataque4) VALUES
-- Linha evolutiva Chikorita
(1, 'Chikorita', 'Grama', NULL, 1, 'Folha Navalha', 'Investida', 'Soporífero', 'Crescimento'),
(2, 'Bayleef', 'Grama', NULL, 2, 'Folha Navalha', 'Bainha de Luz', 'Raio Solar', 'Sintese'),
(3, 'Meganium', 'Grama', NULL, 3, 'Raio Solar', 'Aromaterapia', 'Terremoto', 'Pó Venenoso'),

-- Linha evolutiva Cyndaquil
(4, 'Cyndaquil', 'Fogo', NULL, 1, 'Brasas', 'Investida', 'Fumaça', 'Rugido'),
(5, 'Quilava', 'Fogo', NULL, 2, 'Brasas', 'Lança-chamas', 'Derrubada', 'Rugido'),
(6, 'Typhlosion', 'Fogo', NULL, 3, 'Lança-chamas', 'Erupção', 'Terremoto', 'Raio Solar'),

-- Linha evolutiva Totodile
(7, 'Totodile', 'Água', NULL, 1, 'Pistola d\'Água', 'Mordida', 'Arranhão', 'Dança da Chuva'),
(8, 'Croconaw', 'Água', NULL, 2, 'Mordida', 'Raio de Gelo', 'Hidro Bomba', 'Dança da Chuva'),
(9, 'Feraligatr', 'Água', NULL, 3, 'Hidro Bomba', 'Raio de Gelo', 'Terremoto', 'Garra de Dragão'),

-- Sentret e Furret
(10, 'Sentret', 'Normal', NULL, 1, 'Investida', 'Cauda Chicote', 'Ataque Rápido', 'Hipnose'),
(11, 'Furret', 'Normal', NULL, 2, 'Investida', 'Cauda Chicote', 'Derrubada', 'Substituto'),

-- Hoothoot e Noctowl
(12, 'Hoothoot', 'Normal', 'Voador', 1, 'Hipnose', 'Investida', 'Confusão', 'Ataque de Asa'),
(13, 'Noctowl', 'Normal', 'Voador', 2, 'Psíquico', 'Ataque de Asa', 'Hipnose', 'Rajada de Vento'),

-- Ledyba e Ledian
(14, 'Ledyba', 'Inseto', 'Voador', 1, 'Soco Cometa', 'Supersônico', 'Refletir', 'Ataque de Asa'),
(15, 'Ledian', 'Inseto', 'Voador', 2, 'Soco Cometa', 'Soco de Gelo', 'Soco de Fogo', 'Soco Trovão'),

-- Spinarak e Ariados
(16, 'Spinarak', 'Inseto', 'Venenoso', 1, 'Picada', 'Constrição', 'Tóxico', 'Teia Pegajosa'),
(17, 'Ariados', 'Inseto', 'Venenoso', 2, 'Picada', 'Tóxico', 'Perseguição', 'Teia Pegajosa'),

-- Crobat (evolução de Golbat)
(18, 'Crobat', 'Venenoso', 'Voador', 3, 'Tóxico', 'Golpe Aéreo', 'Perseguição', 'Explosão Sônica'),

-- Chinchou e Lanturn
(19, 'Chinchou', 'Água', 'Elétrico', 1, 'Choque do Trovão', 'Pistola d\'Água', 'Supersônico', 'Raio de Confusão'),
(20, 'Lanturn', 'Água', 'Elétrico', 2, 'Raio', 'Hidro Bomba', 'Supersônico', 'Raio de Confusão'),

-- Pichu
(21, 'Pichu', 'Elétrico', NULL, 1, 'Choque do Trovão', 'Investida', 'Crescimento', 'Cauda de Ferro'),

-- Cleffa
(22, 'Cleffa', 'Normal', NULL, 1, 'Metronomo', 'Investida', 'Encantar', 'Canto'),

-- Igglybuff
(23, 'Igglybuff', 'Normal', 'Fada', 1, 'Canto', 'Investida', 'Tapa Duplo', 'Derrubada'),

-- Togepi e Togetic
(24, 'Togepi', 'Normal', NULL, 1, 'Metronomo', 'Crescimento', 'Doce Beijo', 'Investida'),
(25, 'Togetic', 'Normal', 'Voador', 2, 'Metronomo', 'Doce Beijo', 'Dança das Pétalas', 'Bola de Sombra'),

-- Natu e Xatu
(26, 'Natu', 'Psíquico', 'Voador', 1, 'Confusão', 'Ataque de Asa', 'Refletir', 'Supersônico'),
(27, 'Xatu', 'Psíquico', 'Voador', 2, 'Psíquico', 'Ataque de Asa', 'Rajada de Vento', 'Refletir'),

-- Mareep, Flaaffy e Ampharos
(28, 'Mareep', 'Elétrico', NULL, 1, 'Choque do Trovão', 'Onda de Choque', 'Refletir', 'Supersônico'),
(29, 'Flaaffy', 'Elétrico', NULL, 2, 'Choque do Trovão', 'Onda de Choque', 'Raio', 'Refletir'),
(30, 'Ampharos', 'Elétrico', NULL, 3, 'Raio', 'Onda de Choque', 'Cauda de Ferro', 'Explosão'),

-- Bellossom
(31, 'Bellossom', 'Grama', NULL, 3, 'Raio Solar', 'Pó do Sono', 'Pó Venenoso', 'Dança das Pétalas'),

-- Marill e Azumarill
(32, 'Marill', 'Água', NULL, 1, 'Pistola d\'Água', 'Cauda Chicote', 'Investida', 'Encantar'),
(33, 'Azumarill', 'Água', NULL, 2, 'Hidro Bomba', 'Raio de Gelo', 'Cauda Chicote', 'Força'),

-- Sudowoodo
(34, 'Sudowoodo', 'Pedra', NULL, 1, 'Investida', 'Terremoto', 'Explosão', 'Raio Solar'),

-- Politoed
(35, 'Politoed', 'Água', NULL, 3, 'Hidro Bomba', 'Canto', 'Rajada de Bolhas', 'Lambida'),

-- Hoppip, Skiploom e Jumpluff
(36, 'Hoppip', 'Grama', 'Voador', 1, 'Investida', 'Pó do Sono', 'Síntese', 'Ataque de Asa'),
(37, 'Skiploom', 'Grama', 'Voador', 2, 'Pó do Sono', 'Síntese', 'Ataque de Asa', 'Rajada de Vento'),
(38, 'Jumpluff', 'Grama', 'Voador', 3, 'Pó do Sono', 'Síntese', 'Ataque de Asa', 'Rajada de Vento'),

-- Aipom
(39, 'Aipom', 'Normal', NULL, 1, 'Investida', 'Cauda Chicote', 'Tapa Duplo', 'Bater'),

-- Azulmarill (extra pedido)
(40, 'Azulmarill', 'Água', NULL, 2, 'Hidro Bomba', 'Raio de Gelo', 'Força', 'Encantar')


;
