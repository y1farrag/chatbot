// 1. Interaction Log
def logInteraction(
    interactionLog: List[(Int, String, String)],
    sequenceNumber: Int,
    userInput: String,
    chatbotResponse: String
): List[(Int, String, String)] = {
  interactionLog :+ (sequenceNumber, userInput, chatbotResponse)
}

// 2. List of the questions
val quizQuestions: List[(String, List[String], Map[String, String])] = List(
  (
    "Would you rather visit the past or the future?",
    List("Past", "Future"),
    Map(
      "Past" -> "You appreciate history and reflection.",
      "Future" -> "You're curious and forward-thinking."
    )
  ),
  (
    "Would you rather have unlimited money or unlimited free time?",
    List("Money", "Time"),
    Map(
      "Money" -> "You value success and material goals.",
      "Time" -> "You value freedom and experiences."
    )
  ),
  (
    "Would you rather always be cold or always be hot?",
    List("Cold", "Hot"),
    Map(
      "Cold" -> "You prefer comfort and stillness.",
      "Hot" -> "You embrace energy and intensity."
    )
  ),
  (
    "Would you rather be able to fly or be invisible?",
    List("Fly", "Invisible"),
    Map(
      "Fly" -> "You seek freedom and adventure.",
      "Invisible" -> "You like observing and keeping secrets."
    )
  ),
  (
    "Would you rather live in the city or the countryside?",
    List("City", "Countryside"),
    Map(
      "City" -> "You thrive on energy and people.",
      "Countryside" -> "You enjoy peace and nature."
    )
  ),
  (
    "Would you rather have the ability to teleport anywhere or be able to read minds?",
    List("Teleport", "Read Minds"),
    Map(
      "Teleport" -> "You value freedom and instant movement.",
      "Read Minds" -> "You seek deeper understanding of others."
    )
  ),
  (
    "Would you rather always have to sing instead of speaking or dance everywhere you go?",
    List("Sing", "Dance"),
    Map(
      "Sing" -> "You express yourself through your voice.",
      "Dance" -> "You enjoy expressing energy through movement."
    )
  ),
  (
    "Would you rather live without music or live without movies?",
    List("Music", "Movies"),
    Map(
      "Music" -> "You are deeply connected to sound and rhythm.",
      "Movies" -> "You love storytelling and visual creativity."
    )
  ),
  (
    "Would you rather never use social media again or never watch TV again?",
    List("Social Media", "TV"),
    Map(
      "Social Media" -> "You prefer living more in the present moment.",
      "TV" -> "You enjoy staying updated and entertained."
    )
  ),
  (
    "Would you rather explore space or explore the deep sea?",
    List("Space", "Deep Sea"),
    Map(
      "Space" -> "You dream of distant worlds and adventure.",
      "Deep Sea" -> "You are fascinated by mystery and hidden life."
    )
  ),
  (
    "Would you rather be famous for your intelligence or for your good looks?",
    List("Intelligence", "Good Looks"),
    Map(
      "Intelligence" -> "You value knowledge and wisdom.",
      "Good Looks" -> "You enjoy admiration and appearance."
    )
  ),
  (
    "Would you rather never have to sleep or never have to eat?",
    List("Sleep", "Eat"),
    Map(
      "Sleep" -> "You want more time for experiences.",
      "Eat" -> "You seek efficiency and simplicity."
    )
  ),
  (
    "Would you rather have a rewind button or a pause button on your life?",
    List("Rewind", "Pause"),
    Map(
      "Rewind" -> "You like second chances and reflection.",
      "Pause" -> "You prefer savoring moments carefully."
    )
  ),
  (
    "Would you rather have the ability to speak all languages or be able to talk to animals?",
    List("Languages", "Animals"),
    Map(
      "Languages" -> "You value culture and communication.",
      "Animals" -> "You love nature and creatures."
    )
  ),
  (
    "Would you rather live on a beach or in the mountains?",
    List("Beach", "Mountains"),
    Map(
      "Beach" -> "You enjoy relaxation and sunshine.",
      "Mountains" -> "You love adventure and fresh air."
    )
  )
)

// 3.Chatbot

// 3.1 Greeting Method
def greetUser(): String =
  "Welcome to 'Would You Rather!' Ready for your first choice?"

// 3.2 User Input
def handleUserInput(
    input: String,
    questions: List[(String, List[String], Map[String, String])],
    currentIndex: Int
): (Option[String], Int) = input.toLowerCase match {
  case "yes" =>
    val response = Some(generateResponse(questions, currentIndex))
    (response, currentIndex)
  case "no" =>
    (Some("Okay, maybe next time!"), currentIndex)
  case _ =>
    val currentQuestion = questions(currentIndex)
    val answerResponse = getAnswer(currentQuestion, input)
    (Some(answerResponse), currentIndex + 1)
}

// 3.3 Generate response
def generateResponse(
    questions: List[(String, List[String], Map[String, String])],
    index: Int
): String = {
  if (index >= 0 && index < questions.length)
    questions(index)._1
  else
    "No more questions!"
}

// 3.4 Get the answer
def getAnswer(
    question: (String, List[String], Map[String, String]),
    answer: String
): String = {
  if (question._3.contains(answer))
    question._3(answer)
  else
    "Invalid answer"
}

////////////////////////////////////////////////////////////////////////////
@main def main(): Unit = {
  var interactionLog: List[(Int, String, String)] = List()
  var sequenceNumber = 1
  var currentIndex = 0

  println(greetUser())

  val userInputs =
    List("yes", "Past", "yes", "Money", "yes", "Cold", "yes", "Fly", "no")

  for (input <- userInputs) {
    val result = handleUserInput(input, quizQuestions, currentIndex)
    val responseOption = result._1
    currentIndex = result._2

    responseOption.foreach { response =>
      println("Bot: " + response)
      interactionLog =
        logInteraction(interactionLog, sequenceNumber, input, response)
    }

    if (responseOption.isEmpty) {
      interactionLog =
        logInteraction(interactionLog, sequenceNumber, input, "Invalid input")
    }

    sequenceNumber += 1

  }

  println("\n--- Interaction Log ---")
  interactionLog.foreach(entry =>
    println(s"[${entry._1}] User: ${entry._2} | Bot: ${entry._3}")
  )

}