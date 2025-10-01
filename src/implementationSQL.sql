
-- se otrorgan los permisos a usuario topocos_demo se debe ejecutar como root
GRANT ALL PRIVILEGES ON tabla_viajes_autos.* TO 'topicos_demo'@'localhost';

SELECT * FROM tabla_viajes_autos;


CREATE TABLE `tabla_viajes_autos` (
                                    `id` INT NOT NULL AUTO_INCREMENT,
                                    `marca` varchar(50),
                                    `modelo` varchar(50),
                                    `color` varchar(50),
                                    `tipo transmisión` varchar(50),
                                    `tipo freno` varchar(50),
                                    `número puertas` INT NOT NULL,
                                    `fotografia` varchar(255),
                                    `origen` varchar(50),
                                    `destino` varchar(50),
                                    `kilometraje inicial` INT NOT NULL,
                                    `kilometraje final` INT NOT NULL,
                                    `litros consumidos` INT NOT NULL,
                                    PRIMARY KEY (`id`)
);

-- se modifico el tipo de dato de la columna fotografia
ALTER TABLE viajes_autos.tabla_viajes_autos MODIFY COLUMN fotografia VARCHAR(255);

-- se ingresan los 40 registros de prueba
-- los datos son obtenidos de https://www.gob.mx/cms/uploads/attachment/file/1010737/2026Cata_logo__Rendimientos_250725.pdf
INSERT INTO `tabla_Viajes_Autos` (`marca`, `modelo`, `color`, `tipo transmisión`, `tipo freno`, `número puertas`,
                                `fotografia`, `origen`, `destino`, `kilometraje inicial`, `kilometraje final`, `litros consumidos`)
VALUES ('Toyota', 'Corolla', 'Rojo', 'Manual', 'Disco', 4,
        'images/car_1.jpg', 'Celaya', 'Aguascalientes', 1000, 1500, 20 );

-- Se ingresan los 40 registros de prueba.
-- Los datos de marca y modelo son obtenidos del Catálogo de Rendimiento de Combustible 2026 de la CONUEE.
INSERT INTO `tabla_Viajes_Autos` (`marca`, `modelo`, `color`, `tipo transmisión`, `tipo freno`, `número puertas`, `fotografia`, `origen`, `destino`, `kilometraje inicial`, `kilometraje final`, `litros consumidos`)
VALUES
    ('BUICK', 'ENCORE GX G', 'Blanco', 'CVT', 'Disco', 5, 'images/car_1.jpg', 'Celaya', 'Guadalajara', 15000, 15345, 22),
    ('CHANGAN', 'CS55 PLUS IDD', 'Rojo', 'AUTOMÁTICA', 'Disco', 5, 'images/car_2.jpg', 'Celaya', 'Querétaro', 22100, 22155, 4),
    ('CHEVROLET', 'ONIX B', 'Azul', 'AUTOMÁTICA', 'Disco', 4, 'images/car_3.jpg', 'Celaya', 'Morelia', 8500, 8610, 8),
    ('GMC', 'TERRAIN A', 'Gris Oxford', 'CVT', 'Disco', 5, 'images/car_4.jpg', 'Celaya', 'CDMX', 41200, 41480, 20),
    ('MITSUBISHI', 'OUTLANDER SPORT', 'Plata', 'CVT', 'Disco', 5, 'images/car_5.jpg', 'Celaya', 'San Luis Potosí', 3000, 3210, 15),
    ('SUZUKI', 'DZIRE 1.2L MILD-HYBRID', 'Blanco', 'MANUAL', 'Disco/Tambor', 4, 'images/car_6.jpg', 'Celaya', 'León', 11300, 11405, 5),
    ('CHANGAN', 'EADO PLUS', 'Negro', 'AUTOMÁTICA', 'Disco', 4, 'images/car_7.jpg', 'Celaya', 'Irapuato', 5400, 5450, 4),
    ('CHEVROLET', 'CAPTIVA A', 'Rojo', 'CVT', 'Disco', 5, 'images/car_8.jpg', 'Celaya', 'Puebla', 19800, 20215, 28),
    ('CHANGAN', 'CS95 2WD', 'Gris', 'AUTOMÁTICA', 'Disco', 5, 'images/car_9.jpg', 'Celaya', 'Monterrey', 62000, 62710, 55),
    ('CHEVROLET', 'AVEO E', 'Plata', 'MANUAL', 'Disco/Tambor', 4, 'images/car_10.jpg', 'Celaya', 'Toluca', 9100, 9350, 15),
    ('BUICK', 'ENCORE GX F', 'Azul Marino', 'CVT', 'Disco', 5, 'images/car_11.jpg', 'Celaya', 'Aguascalientes', 25050, 25280, 15),
    ('GMC', 'TERRAIN D', 'Blanco', 'AUTOMÁTICA', 'Disco', 5, 'images/car_12.jpg', 'Celaya', 'Zacatecas', 53000, 53430, 31),
    ('CHEVROLET', 'GROOVE B', 'Rojo', 'CVT', 'Disco', 5, 'images/car_13.jpg', 'Celaya', 'Guanajuato', 12300, 12365, 5),
    ('CHANGAN', 'HONORS', 'Blanco', 'MANUAL', 'Disco/Tambor', 5, 'images/car_14.jpg', 'Celaya', 'San Miguel de Allende', 33000, 33050, 4),
    ('CHEVROLET', 'S10 MAX A', 'Gris', 'MANUAL', 'Disco', 4, 'images/car_15.jpg', 'Celaya', 'Veracruz', 75000, 75800, 70),
    ('SUZUKI', 'DZIRE 1.2L MILD-HYBRID', 'Azul', 'CVT', 'Disco/Tambor', 4, 'images/car_16.jpg', 'Celaya', 'Pachuca', 4500, 4820, 18),
    ('CHANGAN', 'NEW STAR TRUCK', 'Blanco', 'MT', 'Disco/Tambor', 2, 'images/car_17.jpg', 'Celaya', 'Salamanca', 8100, 8130, 3),
    ('CHEVROLET', 'ONIX A', 'Plata', 'MANUAL', 'Disco', 4, 'images/car_18.jpg', 'Celaya', 'Cuernavaca', 13200, 13540, 21),
    ('GMC', 'TERRAIN B', 'Negro', 'AUTOMÁTICA', 'Disco', 5, 'images/car_19.jpg', 'Celaya', 'Tepic', 48000, 48510, 38),
    ('CHANGAN', 'HUNTER E REEV 4X2', 'Gris Oxford', 'AUTOMÁTICA', 'Disco', 4, 'images/car_20.jpg', 'Celaya', 'Mazatlán', 21000, 21780, 48),
    ('CHEVROLET', 'CAPTIVA D', 'Blanco', 'CVT', 'Disco', 5, 'images/car_21.jpg', 'Celaya', 'Oaxaca', 39000, 39680, 50),
    ('MITSUBISHI', 'OUTLANDER SPORT', 'Azul', 'CVT', 'Disco', 5, 'images/car_22.jpg', 'Celaya', 'Cancún', 1800, 3600, 100),
    ('CHEVROLET', 'AVEO G', 'Rojo', 'MANUAL', 'Disco/Tambor', 4, 'images/car_23.jpg', 'Celaya', 'Mérida', 500, 2150, 85),
    ('GMC', 'TERRAIN C', 'Plata', 'AUTOMÁTICA', 'Disco', 5, 'images/car_24.jpg', 'Celaya', 'Tijuana', 61000, 63650, 190),
    ('CHANGAN', 'CS95-4WD', 'Negro', 'AUTOMÁTICA', 'Disco', 5, 'images/car_25.jpg', 'Celaya', 'Chihuahua', 43200, 44450, 105),
    ('CHEVROLET', 'ONIX E', 'Blanco', 'AUTOMÁTICA', 'Disco', 4, 'images/car_26.jpg', 'Celaya', 'Hermosillo', 2800, 4450, 100),
    ('CHEVROLET', 'S10 MAX C', 'Azul', 'MANUAL', 'Disco', 4, 'images/car_27.jpg', 'Celaya', 'Culiacán', 81000, 81950, 85),
    ('CHANGAN', 'HUNTER E REEV 4X4', 'Verde Militar', 'AUTOMÁTICA', 'Disco', 4, 'images/car_28.jpg', 'Celaya', 'Durango', 11500, 12050, 35),
    ('CHEVROLET', 'AVEO C', 'Gris', 'CVT', 'Disco/Tambor', 4, 'images/car_29.jpg', 'Celaya', 'Acapulco', 6700, 7250, 38),
    ('CHEVROLET', 'GROOVE C', 'Blanco', 'CVT', 'Disco', 5, 'images/car_30.jpg', 'Celaya', 'Tuxtla Gutiérrez', 23400, 24450, 75),
    ('CHANGAN', 'EADO PLUS IDD', 'Rojo', 'AUTOMÁTICA', 'Disco', 4, 'images/car_31.jpg', 'Celaya', 'Villahermosa', 1400, 2400, 50),
    ('CHEVROLET', 'ONIX D', 'Negro', 'AUTOMÁTICA', 'Disco', 4, 'images/car_32.jpg', 'Celaya', 'Campeche', 4900, 6400, 78),
    ('GMC', 'TERRAIN A', 'Rojo', 'CVT', 'Disco', 5, 'images/car_33.jpg', 'Celaya', 'La Paz', 55000, 56800, 120),
    ('CHEVROLET', 'CAPTIVA C', 'Gris', 'CVT', 'Disco', 5, 'images/car_34.jpg', 'Celaya', 'Colima', 29000, 29450, 32),
    ('CHANGAN', 'CS55 PLUS IDD', 'Blanco', 'AUTOMÁTICA', 'Disco', 5, 'images/car_35.jpg', 'Celaya', 'Manzanillo', 3100, 3650, 28),
    ('CHEVROLET', 'AVEO F', 'Plata', 'CVT', 'Disco/Tambor', 4, 'images/car_36.jpg', 'Celaya', 'Puerto Vallarta', 9900, 10450, 36),
    ('MITSUBISHI', 'OUTLANDER SPORT', 'Negro', 'CVT', 'Disco', 5, 'images/car_37.jpg', 'Celaya', 'Morelia', 15200, 15310, 9),
    ('SUZUKI', 'DZIRE 1.2L MILD-HYBRID', 'Gris Oxford', 'MANUAL', 'Disco/Tambor', 4, 'images/car_38.jpg', 'Celaya', 'CDMX', 1900, 2180, 13),
    ('CHEVROLET', 'GROOVE A', 'Azul', 'MANUAL', 'Disco', 5, 'images/car_39.jpg', 'Celaya', 'Querétaro', 7600, 7655, 4),
    ('BUICK', 'ENCORE GX G', 'Rojo', 'CVT', 'Disco', 5, 'images/car_40.jpg', 'Celaya', 'León', 33400, 33505, 6);