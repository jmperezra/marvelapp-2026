package edu.iesam.marvelapp.features.superheroes.domain

import javax.inject.Inject

class GetSuperHeroesUseCase @Inject constructor(private val superHeroRepository: SuperHeroRepository) {

    suspend operator fun invoke(): Result<List<SuperHero>> {
        return superHeroRepository.getAll()
    }
}