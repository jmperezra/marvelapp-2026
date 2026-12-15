package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/**
 * Clase encargada de gestionar la fuente de datos: xml, base de datos, API, etc.
 */
class SuperHeroDataRepository(private val xmlLocalDataSource: SuperHeroXmlLocalDataSource) :
    SuperHeroRepository {

    override fun getAll(): List<SuperHero> {
        return listOf(SuperHero("0", "SuperMan", "super-man", "https://iesalonsodemadrigal.centros.educa.jcyl.es/sitio/skins/jcyl/img//enlaces_institucionales/img-educacyl.jpg"),
            SuperHero("1", "SuperWoman", "super-woman", "https://es.wikipedia.org/wiki/Archivo:Android_robot.png"),
            SuperHero("2", "SpiderMan", "spiderman", "https://es.wikipedia.org/wiki/Archivo:Android_robot.png"),
            SuperHero("3", "BatMan", "batman", "https://es.wikipedia.org/wiki/Archivo:Android_robot.png"),
            SuperHero("4", "BatMan2", "batman", "https://es.wikipedia.org/wiki/Archivo:Android_robot.png"),
            SuperHero("5", "BatMan3", "batman", "https://es.wikipedia.org/wiki/Archivo:Android_robot.png"),
            SuperHero("6", "BatMan4", "batman", "https://"),
            SuperHero("7", "BatMan5", "batman", "https://"),
            SuperHero("8", "BatMan6", "batman", "https://"),
            SuperHero("9", "BatMan7", "batman", "https://"),
            )
        //return xmlLocalDataSource.findAll()
    }
}