package structural

// Subsystems
class AudioSystem { fun playAudio() = println("Playing audio...") }
class VideoSystem { fun playVideo() = println("Playing video...") }

// Facade
class MediaFacade(
    private val audio: AudioSystem,
    private val video: VideoSystem
) {
    fun playMovie() {
        audio.playAudio()
        video.playVideo()
        println("Movie started!")
    }
}

// Usage
fun main() {
    val facade = MediaFacade(AudioSystem(), VideoSystem())

    facade.playMovie()
}
