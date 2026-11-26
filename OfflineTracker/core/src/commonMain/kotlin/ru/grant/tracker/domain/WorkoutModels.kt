package ru.grant.tracker.domain

import kotlin.require

enum class MuscleGroup  {
    CHEST, BACK, LEGS, SHOULDERS, ARMS, CORE, CARDIO
}
data class Exercise (
    val id: String,
    val name: String,
    val group: MuscleGroup) {
    init {
    require(id.isNotBlank()) { "id must not be blank" }
    require(name.isNotBlank()) { "Name must not be blank" }
    }
}

data class WorkoutSet (
    val id: String,
    val reps: Int,
    val weightKg: Double,
    val isCompleted: Boolean = false,
) {
    init {
        require(reps > 0) { "reps must not be empty" }
        require(weightKg >= 0.0) { "weightKg must not be empty" }
    }
    val volumeKg: Double
        get() = reps * weightKg
}

data class WorkoutExercise(
    val id: String,
    val exercise: Exercise,
    val sets: List<WorkoutSet>,
)   {
    val totalVolumeKg: Double
        get() = sets.sumOf { it.volumeKg }
}

data class Workout(
    val id: String,
    val title: String,
    val createdAtEpochMillis: Long,
    val exercises: List<WorkoutExercise>
) {
    init {
        require(title.isNotBlank()) { "Title  must not be blank" }
    }
    val totalVolumeKg: Double
        get() = exercises.sumOf { it.totalVolumeKg }
}




