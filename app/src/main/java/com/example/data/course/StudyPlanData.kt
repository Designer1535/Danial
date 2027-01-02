package com.example.data.course

sealed class StudyPlanAction {
    data class OpenUnit(val unitId: String) : StudyPlanAction()
    data class OpenScene3d(val sceneId: String) : StudyPlanAction()
    data class OpenMockExam(val examId: String) : StudyPlanAction()
    data object OpenReview : StudyPlanAction()
    data object OpenExamsHub : StudyPlanAction()
    data object OpenAiRoleplay : StudyPlanAction()
}

enum class StudyTaskKind(val badge: String) {
    LESSON("Lesson"),
    PRACTICE("Practice"),
    SCENE_3D("3D Scene"),
    AI_CHAT("AI Chat"),
    WEEKLY_REVIEW("Weekly Review"),
    MOCK_TEST("Mock Test"),
    REST("Light Review")
}

data class StudyDayTask(
    val dayShort: String,
    val title: String,
    val detail: String,
    val minutes: Int,
    val kind: StudyTaskKind,
    val action: StudyPlanAction
)

data class StudyWeekPlan(
    val weekNumber: Int,
    val title: String,
    val focusSummary: String,
    val days: List<StudyDayTask>
)

data class StudyMonthPlan(
    val monthNumber: Int,
    val title: String,
    val cefrRange: String,
    val milestone: String,
    val trackedUnitIds: List<String>,
    val trackedMockIds: List<String>,
    val weeks: List<StudyWeekPlan>
)

object StudyPlanData {

    private fun weekDays(
        unitId: String,
        unitCode: String,
        unitTopic: String,
        immersionTitle: String,
        immersionDetail: String,
        immersionKind: StudyTaskKind,
        immersionAction: StudyPlanAction,
        reviewTitle: String,
        sundayTitle: String,
        sundayDetail: String,
        sundayKind: StudyTaskKind = StudyTaskKind.REST,
        sundayAction: StudyPlanAction = StudyPlanAction.OpenReview,
        sundayMinutes: Int = 15
    ): List<StudyDayTask> = listOf(
        StudyDayTask(
            dayShort = "Mon",
            title = "$unitCode Words & Articles",
            detail = "Learn key vocabulary for $unitTopic with audio and gender colors.",
            minutes = 25,
            kind = StudyTaskKind.LESSON,
            action = StudyPlanAction.OpenUnit(unitId)
        ),
        StudyDayTask(
            dayShort = "Tue",
            title = "$unitCode Grammar & Dialogue",
            detail = "Study the core grammar tip and listen to the character dialogue.",
            minutes = 25,
            kind = StudyTaskKind.LESSON,
            action = StudyPlanAction.OpenUnit(unitId)
        ),
        StudyDayTask(
            dayShort = "Wed",
            title = "$unitCode Practice Drills",
            detail = "Complete listening, matching, word-order, and speaking drills.",
            minutes = 25,
            kind = StudyTaskKind.PRACTICE,
            action = StudyPlanAction.OpenUnit(unitId)
        ),
        StudyDayTask(
            dayShort = "Thu",
            title = immersionTitle,
            detail = immersionDetail,
            minutes = 20,
            kind = immersionKind,
            action = immersionAction
        ),
        StudyDayTask(
            dayShort = "Fri",
            title = "$unitCode Chapter Test (70%+)",
            detail = "Pass the chapter test to unlock the next unit in your path.",
            minutes = 25,
            kind = StudyTaskKind.LESSON,
            action = StudyPlanAction.OpenUnit(unitId)
        ),
        StudyDayTask(
            dayShort = "Sat",
            title = reviewTitle,
            detail = "Clear due spaced-repetition cards and fix mistakes from this week.",
            minutes = 20,
            kind = StudyTaskKind.WEEKLY_REVIEW,
            action = StudyPlanAction.OpenReview
        ),
        StudyDayTask(
            dayShort = "Sun",
            title = sundayTitle,
            detail = sundayDetail,
            minutes = sundayMinutes,
            kind = sundayKind,
            action = sundayAction
        )
    )

    val months: List<StudyMonthPlan> = listOf(
        StudyMonthPlan(
            monthNumber = 1,
            title = "Month 1: Foundations & Daily Life",
            cefrRange = "A1 Revision → A2-2",
            milestone = "Complete A1-1, A2-1, A2-2, Café 3D, and A2 Mock 1",
            trackedUnitIds = listOf("A1_1", "A2_1", "A2_2"),
            trackedMockIds = listOf("a2_mock_1"),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 1,
                    title = "A1 Quick Revision",
                    focusSummary = "der/die/das, sein/haben, Akkusativ basics & introductions",
                    days = weekDays(
                        unitId = "A1_1",
                        unitCode = "A1-1",
                        unitTopic = "Basics & Everyday German",
                        immersionTitle = "Café 3D Lesson with Lena",
                        immersionDetail = "Tap objects in 3D, hear German articles, and order politely.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("cafe"),
                        reviewTitle = "Week 1 Review: Articles & Polite Phrases",
                        sundayTitle = "Easy Audio Replay",
                        sundayDetail = "Replay A1-1 dialogue in Slow mode and clear any due cards."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 2,
                    title = "Daily Routine & Time",
                    focusSummary = "Separable verbs, reflexive verbs & um/am/von...bis",
                    days = weekDays(
                        unitId = "A2_1",
                        unitCode = "A2-1",
                        unitTopic = "Daily Routine",
                        immersionTitle = "AI Role-Play: Morning Café Chat",
                        immersionDetail = "Practice greeting and ordering in German with instant feedback.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 2 Review: Separable Verbs",
                        sundayTitle = "Speaking Warm-Up",
                        sundayDetail = "Re-practice sentences about your morning and work schedule."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 3,
                    title = "Housing & City Directions",
                    focusSummary = "Two-way prepositions (Wo? Dativ vs Wohin? Akkusativ)",
                    days = weekDays(
                        unitId = "A2_2",
                        unitCode = "A2-2",
                        unitTopic = "Housing & City",
                        immersionTitle = "AI Role-Play: Apartment Hunting",
                        immersionDetail = "Ask Sara about rent, rooms, and moving-in details.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 3 Review: Wo? vs Wohin?",
                        sundayTitle = "Direction Drill",
                        sundayDetail = "Review left/right/straight ahead and apartment vocabulary."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 4,
                    title = "Month 1 Consolidation & Mock Test",
                    focusSummary = "Review A1-1 to A2-2 and take your first Goethe A2 mock exam",
                    days = weekDays(
                        unitId = "A2_2",
                        unitCode = "A2-2",
                        unitTopic = "Housing & City Review",
                        immersionTitle = "Café 3D Score Boost",
                        immersionDetail = "Re-run Lena's café scene without subtitles and aim for 100%.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("cafe"),
                        reviewTitle = "Month 1 Review: Full Mistake Queue",
                        sundayTitle = "Monthly Test: A2 Mock Exam 1",
                        sundayDetail = "15-minute timed Goethe-style test (60% in all 4 skills).",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_1"),
                        sundayMinutes = 25
                    )
                )
            )
        ),
        StudyMonthPlan(
            monthNumber = 2,
            title = "Month 2: Real-World A2 Skills",
            cefrRange = "A2-3 → A2-5",
            milestone = "Complete A2-3 to A2-5, Supermarket & Clinic 3D, and A2 Mocks 2–3",
            trackedUnitIds = listOf("A2_3", "A2_4", "A2_5"),
            trackedMockIds = listOf("a2_mock_2", "a2_mock_3"),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 5,
                    title = "Shopping & Comparisons",
                    focusSummary = "Komparativ (besser als / genauso wie), prices & returns",
                    days = weekDays(
                        unitId = "A2_3",
                        unitCode = "A2-3",
                        unitTopic = "Shopping & Money",
                        immersionTitle = "Supermarket 3D Lesson",
                        immersionDetail = "Tap groceries, check prices, and pay at the checkout in 3D.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("supermarket"),
                        reviewTitle = "Week 5 Review: Shopping & Numbers",
                        sundayTitle = "Receipt & Price Check",
                        sundayDetail = "Clear due vocab cards and listen to price numbers in Slow mode."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 6,
                    title = "Health & Doctor Visits",
                    focusSummary = "Modal verbs (sollen, müssen, dürfen) & sick notes",
                    days = weekDays(
                        unitId = "A2_4",
                        unitCode = "A2-4",
                        unitTopic = "Health & Doctor",
                        immersionTitle = "Doctor's Clinic 3D Lesson",
                        immersionDetail = "Describe symptoms, listen to advice, and pass the clinic quiz.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("clinic"),
                        reviewTitle = "Week 6 Review: Modal Verbs",
                        sundayTitle = "Monthly Test: A2 Mock Exam 2",
                        sundayDetail = "Timed 4-skill A2 exam checkpoint mid-month.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_2"),
                        sundayMinutes = 25
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 7,
                    title = "Work & Spoken Past Tense",
                    focusSummary = "Perfekt (haben/sein + Partizip II), war/hatte & office emails",
                    days = weekDays(
                        unitId = "A2_5",
                        unitCode = "A2-5",
                        unitTopic = "Work & Office",
                        immersionTitle = "AI Role-Play: Doctor or Office Chat",
                        immersionDetail = "Practice explaining a sick note or finished task in German.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 7 Review: haben vs sein",
                        sundayTitle = "Email Writing Check",
                        sundayDetail = "Review formal email greetings and past-tense word order."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 8,
                    title = "Month 2 Consolidation & Mock Test",
                    focusSummary = "Master A2-3 to A2-5 and unlock 2 of 3 required A2 mocks",
                    days = weekDays(
                        unitId = "A2_5",
                        unitCode = "A2-5",
                        unitTopic = "Work & Past Tense Review",
                        immersionTitle = "Clinic 3D Replay",
                        immersionDetail = "Repeat the doctor visit with subtitles turned off.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("clinic"),
                        reviewTitle = "Month 2 Review: Weakest Skill Fix",
                        sundayTitle = "Monthly Test: A2 Mock Exam 3",
                        sundayDetail = "Pass 3 A2 mocks total to unlock the entire B1 level!",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_3"),
                        sundayMinutes = 25
                    )
                )
            )
        ),
        StudyMonthPlan(
            monthNumber = 3,
            title = "Month 3: Finishing A2 & Exam Mastery",
            cefrRange = "A2-6 → A2-7 + Exam Gate",
            milestone = "Finish A2-6 & A2-7, Station & Workshop 3D, and A2 Mocks 4–6",
            trackedUnitIds = listOf("A2_6", "A2_7"),
            trackedMockIds = listOf("a2_mock_4", "a2_mock_5", "a2_mock_6"),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 9,
                    title = "Travel & Subordinate Clauses",
                    focusSummary = "weil, dass, wenn (verb at the end) & train announcements",
                    days = weekDays(
                        unitId = "A2_6",
                        unitCode = "A2-6",
                        unitTopic = "Travel & Transport",
                        immersionTitle = "Train Station 3D Lesson",
                        immersionDetail = "Check platforms, buy tickets, and respond to delays in 3D.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("station"),
                        reviewTitle = "Week 9 Review: weil/dass/wenn",
                        sundayTitle = "A2 Mock Exam 4",
                        sundayDetail = "Keep your exam timing sharp across all 4 skills.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_4"),
                        sundayMinutes = 25
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 10,
                    title = "Free Time & Dativ Verbs",
                    focusSummary = "helfen, gefallen, gehören, danken & invitation replies",
                    days = weekDays(
                        unitId = "A2_7",
                        unitCode = "A2-7",
                        unitTopic = "Free Time & Friends",
                        immersionTitle = "Car Workshop 3D with Omar",
                        immersionDetail = "Tap car parts, learn articles, and chat with Omar in 3D.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("workshop"),
                        reviewTitle = "Week 10 Review: Dativ Pronouns",
                        sundayTitle = "Light Spaced Review",
                        sundayDetail = "Practice mir/dir/ihm/ihr/Ihnen flashcards in Review."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 11,
                    title = "A2 Speaking & Listening Sprint",
                    focusSummary = "Revisit 3D dialogues and build confidence for mock exams",
                    days = weekDays(
                        unitId = "A2_7",
                        unitCode = "A2-7",
                        unitTopic = "Invitations & Opinions",
                        immersionTitle = "AI Role-Play: Train Station Help",
                        immersionDetail = "Ask about connections, tickets, and delays freely.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 11 Review: Full A2 Deck",
                        sundayTitle = "A2 Mock Exam 5",
                        sundayDetail = "Timed 15-minute Goethe-style A2 exam practice.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_5"),
                        sundayMinutes = 25
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 12,
                    title = "Final A2 Exam Week",
                    focusSummary = "Clear every mistake and pass A2 Mock 6 to enter B1 strong",
                    days = weekDays(
                        unitId = "A2_6",
                        unitCode = "A2-6",
                        unitTopic = "Travel & Clauses Recap",
                        immersionTitle = "AI Role-Play: Omar's Car Workshop",
                        immersionDetail = "Explain a car problem and negotiate a repair time.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Month 3 Review: Exam Mistake Clinic",
                        sundayTitle = "Monthly Test: A2 Mock Exam 6",
                        sundayDetail = "Final A2 mock! Make sure 3+ A2 mocks are passed to unlock B1.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("a2_mock_6"),
                        sundayMinutes = 25
                    )
                )
            )
        ),
        StudyMonthPlan(
            monthNumber = 4,
            title = "Month 4: Entering B1 Fluency",
            cefrRange = "B1-1 → B1-3",
            milestone = "Complete B1-1 to B1-3 and pass B1 Mocks 1–2",
            trackedUnitIds = listOf("B1_1", "B1_2", "B1_3"),
            trackedMockIds = listOf("b1_mock_1", "b1_mock_2"),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 13,
                    title = "Future Plans & Goals",
                    focusSummary = "werden + Infinitiv & expressing clear life/career plans",
                    days = weekDays(
                        unitId = "B1_1",
                        unitCode = "B1-1",
                        unitTopic = "Future & Plans",
                        immersionTitle = "AI Role-Play: Job Interview",
                        immersionDetail = "Tell Herr Weber about your goals and experience in German.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 13 Review: Future Tense",
                        sundayTitle = "Listening Confidence Check",
                        sundayDetail = "Replay B1-1 dialogue once normal, once without translation."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 14,
                    title = "Work, Career & Applications",
                    focusSummary = "Adjective endings, formal letters & interview skills",
                    days = weekDays(
                        unitId = "B1_2",
                        unitCode = "B1-2",
                        unitTopic = "Work & Applications",
                        immersionTitle = "AI Role-Play: Workplace Negotiation",
                        immersionDetail = "Practice polite formal 'Sie' responses with Herr Weber.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 14 Review: Adjective Endings",
                        sundayTitle = "B1 Mock Exam 1",
                        sundayDetail = "20-minute timed Goethe-style B1 test across all 4 skills.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_1"),
                        sundayMinutes = 30
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 15,
                    title = "Housing & Neighborhood Life",
                    focusSummary = "um...zu / damit purpose clauses & formal requests",
                    days = weekDays(
                        unitId = "B1_3",
                        unitCode = "B1-3",
                        unitTopic = "Living & Problems",
                        immersionTitle = "AI Role-Play: Landlord Chat",
                        immersionDetail = "Report a heating issue and agree on a repair date.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 15 Review: um...zu vs damit",
                        sundayTitle = "Light Review Day",
                        sundayDetail = "Clear due flashcards and read one short email aloud."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 16,
                    title = "Month 4 Consolidation & Mock Test",
                    focusSummary = "Lock in B1-1 to B1-3 structures and tackle B1 Mock 2",
                    days = weekDays(
                        unitId = "B1_3",
                        unitCode = "B1-3",
                        unitTopic = "Housing & Clauses Review",
                        immersionTitle = "Station 3D Speed Run",
                        immersionDetail = "Review station announcements at full speed.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("station"),
                        reviewTitle = "Month 4 Review: B1 Mistake Queue",
                        sundayTitle = "Monthly Test: B1 Mock Exam 2",
                        sundayDetail = "Second B1 mock exam checkpoint (60% per skill).",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_2"),
                        sundayMinutes = 30
                    )
                )
            )
        ),
        StudyMonthPlan(
            monthNumber = 5,
            title = "Month 5: B1 Mastery & B2 Unlock",
            cefrRange = "B1-4 → B1-6 + Exam Gate",
            milestone = "Complete B1-4 to B1-6 and pass 3+ B1 mocks to unlock B2",
            trackedUnitIds = listOf("B1_4", "B1_5", "B1_6"),
            trackedMockIds = listOf("b1_mock_3", "b1_mock_4", "b1_mock_5", "b1_mock_6"),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 17,
                    title = "Media & Polite Wishes",
                    focusSummary = "Konjunktiv II (würde / könnte / hätte) & opinions",
                    days = weekDays(
                        unitId = "B1_4",
                        unitCode = "B1-4",
                        unitTopic = "Media & Communication",
                        immersionTitle = "AI Role-Play: Polite Complaint",
                        immersionDetail = "Use 'könnten' and 'würden' to solve a problem smoothly.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 17 Review: Konjunktiv II",
                        sundayTitle = "B1 Mock Exam 3",
                        sundayDetail = "Pass 3 B1 mocks total to unlock the entire B2 level!",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_3"),
                        sundayMinutes = 30
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 18,
                    title = "Environment & Relative Clauses",
                    focusSummary = "Relativsätze (der/die/das/den/dem) & arguments",
                    days = weekDays(
                        unitId = "B1_5",
                        unitCode = "B1-5",
                        unitTopic = "Environment & Everyday",
                        immersionTitle = "AI Role-Play: Recycling & City Debate",
                        immersionDetail = "Give two short pros and cons in German.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 18 Review: Relative Clauses",
                        sundayTitle = "B1 Mock Exam 4",
                        sundayDetail = "Timed 4-skill B1 practice exam.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_4"),
                        sundayMinutes = 30
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 19,
                    title = "News, Processes & Passive Voice",
                    focusSummary = "Passiv (wird gemacht / wurde gebaut) & reading speed",
                    days = weekDays(
                        unitId = "B1_6",
                        unitCode = "B1-6",
                        unitTopic = "Culture & Society",
                        immersionTitle = "Workshop 3D Replay",
                        immersionDetail = "Review technical words with Omar at normal speed.",
                        immersionKind = StudyTaskKind.SCENE_3D,
                        immersionAction = StudyPlanAction.OpenScene3d("workshop"),
                        reviewTitle = "Week 19 Review: Passive Voice",
                        sundayTitle = "B1 Mock Exam 5",
                        sundayDetail = "Push your reading and writing score higher.",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_5"),
                        sundayMinutes = 30
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 20,
                    title = "Final B1 Exam Gate",
                    focusSummary = "Complete B1-6 review and pass B1 Mock 6 before B2",
                    days = weekDays(
                        unitId = "B1_6",
                        unitCode = "B1-6",
                        unitTopic = "B1 Full Recap",
                        immersionTitle = "AI Role-Play: Free Conversation",
                        immersionDetail = "Chat 5+ turns in German without switching to English.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Month 5 Review: Full B1 Mistake Queue",
                        sundayTitle = "Monthly Test: B1 Mock Exam 6",
                        sundayDetail = "Final B1 mock exam — celebrate unlocking B2!",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenMockExam("b1_mock_6"),
                        sundayMinutes = 30
                    )
                )
            )
        ),
        StudyMonthPlan(
            monthNumber = 6,
            title = "Month 6: B2 Precision & Graduation",
            cefrRange = "B2-1 → B2-5",
            milestone = "Complete all 5 B2 units and finalize your review queue",
            trackedUnitIds = listOf("B2_1", "B2_2", "B2_3", "B2_4", "B2_5"),
            trackedMockIds = emptyList(),
            weeks = listOf(
                StudyWeekPlan(
                    weekNumber = 21,
                    title = "Debating & Double Connectors",
                    focusSummary = "sowohl...als auch, weder...noch, nicht nur...sondern auch",
                    days = weekDays(
                        unitId = "B2_1",
                        unitCode = "B2-1",
                        unitTopic = "Opinions & Debates",
                        immersionTitle = "AI Role-Play: Debate a Topic",
                        immersionDetail = "Present a clear argument and handle a polite counterpoint.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 21 Review: Double Connectors",
                        sundayTitle = "Bonus Speaking Drill",
                        sundayDetail = "Practice expressing agreement and polite disagreement."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 22,
                    title = "Formal Writing & Nominalization",
                    focusSummary = "B2-2 formal business language & B2-3 science/study connectors",
                    days = weekDays(
                        unitId = "B2_2",
                        unitCode = "B2-2",
                        unitTopic = "Professional & Business",
                        immersionTitle = "B2-3 Core Grammar Preview",
                        immersionDetail = "Jump into B2-3 words for research, trends, and studies.",
                        immersionKind = StudyTaskKind.LESSON,
                        immersionAction = StudyPlanAction.OpenUnit("B2_3"),
                        reviewTitle = "Week 22 Review: Nominalization",
                        sundayTitle = "B2-3 Chapter Test Check",
                        sundayDetail = "Complete B2-3 practice and test to stay on track.",
                        sundayKind = StudyTaskKind.PRACTICE,
                        sundayAction = StudyPlanAction.OpenUnit("B2_3"),
                        sundayMinutes = 25
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 23,
                    title = "Society, Culture & Advanced Grammar",
                    focusSummary = "Indirekte Rede (Konjunktiv I) & complex texts",
                    days = weekDays(
                        unitId = "B2_4",
                        unitCode = "B2-4",
                        unitTopic = "Society & Culture",
                        immersionTitle = "AI Role-Play: News Summary",
                        immersionDetail = "Summarize a short event using reported speech.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Week 23 Review: Konjunktiv I",
                        sundayTitle = "Light Review Day",
                        sundayDetail = "Clear any overdue spaced-repetition flashcards."
                    )
                ),
                StudyWeekPlan(
                    weekNumber = 24,
                    title = "B2 Capstone & 6-Month Wrap-Up",
                    focusSummary = "Complete B2-5, revisit your favorite 3D scene & exam hub",
                    days = weekDays(
                        unitId = "B2_5",
                        unitCode = "B2-5",
                        unitTopic = "Global Issues & Fluency",
                        immersionTitle = "AI Role-Play: Final Oral Exam Prep",
                        immersionDetail = "Run a 10-turn German conversation across work and travel.",
                        immersionKind = StudyTaskKind.AI_CHAT,
                        immersionAction = StudyPlanAction.OpenAiRoleplay,
                        reviewTitle = "Final Review: Zero Due Cards!",
                        sundayTitle = "Graduation Check: Exam Hub",
                        sundayDetail = "Re-check all 12 mock exam scores and export your JSON backup!",
                        sundayKind = StudyTaskKind.MOCK_TEST,
                        sundayAction = StudyPlanAction.OpenExamsHub,
                        sundayMinutes = 20
                    )
                )
            )
        )
    )
}
