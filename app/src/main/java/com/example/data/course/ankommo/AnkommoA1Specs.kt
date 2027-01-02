package com.example.data.course.ankommo

import com.example.data.course.CefrLevel
import com.example.data.course.Speaker
import com.example.data.course.WordGender
import com.example.data.course.WordVisualKey

/**
 * 21 additional A1 chapters (A1_6..A1_26), completing Ankommo's exact 27-chapter A1 track.
 */
object AnkommoA1Specs {
    val chapters: List<AnkommoTopicSpec> = listOf(
        spec(
            "A1_6", "A1-6", "Länder, Sprachen & Herkunft", "Countries, languages and asking where someone is from",
            "kommen aus • sprechen", "Subjekt + spreche/komme aus + Land/Sprache",
            "Use 'aus' with countries and do not add an article for most countries.",
            "Say 'Ich komme aus Pakistan' — not 'Ich komme von Pakistan'.",
            Speaker.SARA, Speaker.ALI, WordVisualKey.MAP_COMPASS,
            listOf(
                AnkommoVocabEntry("Land", WordGender.DAS, "country", "Mein Land ist sehr schön.", "My country is very beautiful."),
                AnkommoVocabEntry("Sprache", WordGender.DIE, "language", "Welche Sprache sprichst du?", "Which language do you speak?"),
                AnkommoVocabEntry("Heimat", WordGender.DIE, "homeland", "Meine Heimat liegt in Asien.", "My homeland is in Asia."),
                AnkommoVocabEntry("Deutsch", WordGender.NONE, "German", "Ich lerne jeden Tag Deutsch.", "I learn German every day.")
            ),
            "Ich komme aus Pakistan und spreche Urdu und Deutsch.", "I come from Pakistan and speak Urdu and German.",
            "Woher kommst du und welche Sprachen sprichst du?", "Where are you from and which languages do you speak?"
        ),
        spec(
            "A1_7", "A1-7", "Berufe & Arbeitsplatz", "Jobs, workplaces and introducing your profession",
            "Berufe ohne Artikel • sein", "Ich bin + Beruf (kein 'ein')",
            "In German you normally omit 'ein/eine' before professions after 'sein'.",
            "Say 'Ich bin Lehrer' — not 'Ich bin ein Lehrer'.",
            Speaker.HERR_WEBER, Speaker.LENA, WordVisualKey.OFFICE_MEETING,
            listOf(
                AnkommoVocabEntry("Beruf", WordGender.DER, "profession", "Was machen Sie von Beruf?", "What is your profession?"),
                AnkommoVocabEntry("Arzt", WordGender.DER, "doctor", "Mein Bruder ist Arzt.", "My brother is a doctor."),
                AnkommoVocabEntry("Lehrerin", WordGender.DIE, "female teacher", "Sara ist eine gute Lehrerin.", "Sara is a good teacher."),
                AnkommoVocabEntry("Büro", WordGender.DAS, "office", "Ich arbeite im Büro.", "I work in the office.")
            ),
            "Ich arbeite von Montag bis Freitag im Büro.", "I work in the office from Monday to Friday.",
            "Was machen Sie von Beruf?", "What do you do for work?"
        ),
        spec(
            "A1_8", "A1-8", "Tagesablauf & Uhrzeiten", "Morning to evening routine with simple times",
            "Trennbare Verben • um", "Ich + stehe + um 7 Uhr + auf",
            "Separable verb prefixes like 'auf-' jump to the very end of a main clause.",
            "Say 'Ich stehe früh auf' — never 'Ich aufstehe früh'.",
            Speaker.ALI, Speaker.SARA, WordVisualKey.ALARM_CLOCK,
            listOf(
                AnkommoVocabEntry("Wecker", WordGender.DER, "alarm clock", "Der Wecker klingelt um sechs Uhr.", "The alarm rings at six o'clock."),
                AnkommoVocabEntry("Frühstück", WordGender.DAS, "breakfast", "Das Frühstück ist fertig.", "Breakfast is ready."),
                AnkommoVocabEntry("Pause", WordGender.DIE, "break", "Um zwölf Uhr mache ich Pause.", "At twelve o'clock I take a break."),
                AnkommoVocabEntry("Abend", WordGender.DER, "evening", "Am Abend lerne ich Deutsch.", "In the evening I study German.")
            ),
            "Ich stehe um sieben Uhr auf und trinke Kaffee.", "I wake up at seven o'clock and drink coffee.",
            "Wann stehst du morgens auf?", "When do you wake up in the morning?"
        ),
        spec(
            "A1_9", "A1-9", "Im Supermarkt einkaufen", "Groceries, quantities, packaging and checkout phrases",
            "Akkusativ • brauchen/kaufen", "Ich brauche + einen/eine/ein + Nomen",
            "Masculine 'der/ein' becomes 'den/einen' as the direct object (Akkusativ).",
            "Say 'Ich kaufe einen Apfel' — not 'Ich kaufe ein Apfel'.",
            Speaker.LENA, Speaker.OMAR, WordVisualKey.SHOPPING_BAG,
            listOf(
                AnkommoVocabEntry("Brot", WordGender.DAS, "bread", "Ich brauche ein frisches Brot.", "I need a fresh loaf of bread."),
                AnkommoVocabEntry("Milch", WordGender.DIE, "milk", "Die Milch steht im Kühlschrank.", "The milk is in the fridge."),
                AnkommoVocabEntry("Kasse", WordGender.DIE, "checkout", "Wo ist bitte die Kasse?", "Where is the checkout, please?"),
                AnkommoVocabEntry("Tüte", WordGender.DIE, "bag", "Brauchen Sie eine Tüte?", "Do you need a bag?")
            ),
            "Ich kaufe einen Liter Milch und ein Brot.", "I buy a liter of milk and a loaf of bread.",
            "Was brauchst du heute aus dem Supermarkt?", "What do you need from the supermarket today?"
        ),
        spec(
            "A1_10", "A1-10", "Essen, Trinken & Restaurant", "Ordering meals, tastes and paying the bill",
            "möchten • gern/lieber", "Ich möchte + bitte + Essen",
            "Use 'möchten' instead of 'wollen' when ordering politely at a restaurant.",
            "Say 'Ich möchte eine Suppe' instead of blunt 'Ich will eine Suppe'.",
            Speaker.LENA, Speaker.ALI, WordVisualKey.COFFEE_BREAKFAST,
            listOf(
                AnkommoVocabEntry("Speisekarte", WordGender.DIE, "menu", "Die Speisekarte, bitte!", "The menu, please!"),
                AnkommoVocabEntry("Wasser", WordGender.DAS, "water", "Ein Glas Wasser ohne Kohlensäure.", "A glass of still water."),
                AnkommoVocabEntry("Rechnung", WordGender.DIE, "bill", "Wir möchten bitte zahlen, die Rechnung.", "We would like to pay, the bill please."),
                AnkommoVocabEntry("Kellner", WordGender.DER, "waiter", "Der Kellner bringt das Essen.", "The waiter brings the food.")
            ),
            "Ich möchte bitte eine Suppe und ein Wasser.", "I would like a soup and a water, please.",
            "Was möchten Sie essen und trinken?", "What would you like to eat and drink?"
        ),
        spec(
            "A1_11", "A1-11", "Kleidung & Farben", "Shopping for clothes, colors and trying on sizes",
            "Adjektive prädikativ • tragen", "Die Jacke ist + Farbe/Größe",
            "Use 'stehen' or 'passen' with Dativ when talking about fit or look.",
            "Check article: der Pullover, die Hose, das Hemd.",
            Speaker.LENA, Speaker.OMAR, WordVisualKey.GET_DRESSED,
            listOf(
                AnkommoVocabEntry("Jacke", WordGender.DIE, "jacket", "Die blaue Jacke gefällt mir.", "I like the blue jacket."),
                AnkommoVocabEntry("Hose", WordGender.DIE, "pants", "Die Hose ist etwas zu lang.", "The pants are a bit too long."),
                AnkommoVocabEntry("Hemd", WordGender.DAS, "shirt", "Das weiße Hemd passt gut.", "The white shirt fits well."),
                AnkommoVocabEntry("Größe", WordGender.DIE, "size", "Haben Sie das in Größe M?", "Do you have this in size M?")
            ),
            "Die schwarze Jacke passt mir in Größe L.", "The black jacket fits me in size L.",
            "Welche Farbe und Größe suchen Sie?", "Which color and size are you looking for?"
        ),
        spec(
            "A1_12", "A1-12", "Möbel & Zimmer einrichten", "Furniture, rooms and describing where things are",
            "Präpositionen • in/auf/unter", "Der Tisch steht + im Wohnzimmer",
            "Use 'stehen' for upright items, 'liegen' for flat items, and 'hängen' for wall items.",
            "Always memorize gender with the room word: die Küche, das Bad, der Flur.",
            Speaker.SARA, Speaker.BRUNO, WordVisualKey.HOME_KEY,
            listOf(
                AnkommoVocabEntry("Tisch", WordGender.DER, "table", "Der Tisch steht in der Küche.", "The table is in the kitchen."),
                AnkommoVocabEntry("Stuhl", WordGender.DER, "chair", "Wir brauchen vier neue Stühle.", "We need four new chairs."),
                AnkommoVocabEntry("Sofa", WordGender.DAS, "sofa", "Das Sofa ist sehr bequem.", "The sofa is very comfortable."),
                AnkommoVocabEntry("Lampe", WordGender.DIE, "lamp", "Die Lampe hängt über dem Tisch.", "The lamp hangs over the table.")
            ),
            "Das Sofa steht im Wohnzimmer neben dem Fenster.", "The sofa is in the living room next to the window.",
            "Welche Möbel hast du in deinem Zimmer?", "Which furniture do you have in your room?"
        ),
        spec(
            "A1_13", "A1-13", "Wetter & Jahreszeiten", "Forecasts, seasons, temperatures and clothing advice",
            "es + Wetterverb", "Es regnet / Es schneit / Es ist kalt",
            "German uses impersonal 'es' for almost every weather expression.",
            "Say 'Es ist kalt' — never 'Heute kalt'.",
            Speaker.ALI, Speaker.LENA, WordVisualKey.MAP_COMPASS,
            listOf(
                AnkommoVocabEntry("Wetter", WordGender.DAS, "weather", "Wie ist das Wetter heute?", "How is the weather today?"),
                AnkommoVocabEntry("Sonne", WordGender.DIE, "sun", "Heute scheint die Sonne.", "Today the sun is shining."),
                AnkommoVocabEntry("Regen", WordGender.DER, "rain", "Nimm bei Regen einen Schirm mit.", "Take an umbrella when it rains."),
                AnkommoVocabEntry("Winter", WordGender.DER, "winter", "Im Winter ist es oft sehr kalt.", "In winter it is often very cold.")
            ),
            "Heute regnet es, aber morgen scheint die Sonne.", "Today it is raining, but tomorrow the sun shines.",
            "Wie ist das Wetter in deiner Stadt?", "How is the weather in your city?"
        ),
        spec(
            "A1_14", "A1-14", "Hobbys & Freizeit", "Talking about hobbies, sports and free-time plans",
            "gern + Verb", "Ich + spiele/koche/lese + gern",
            "Express likes by placing 'gern' right after the verb or short object.",
            "Say 'Ich schwimme gern' instead of 'Ich mag schwimmen'.",
            Speaker.OMAR, Speaker.LENA, WordVisualKey.HOBBY_MEDIA,
            listOf(
                AnkommoVocabEntry("Hobby", WordGender.DAS, "hobby", "Mein Hobby ist Fotografieren.", "My hobby is photography."),
                AnkommoVocabEntry("Fußball", WordGender.DER, "football/soccer", "Am Samstag spiele ich Fußball.", "On Saturday I play soccer."),
                AnkommoVocabEntry("Musik", WordGender.DIE, "music", "Ich höre abends gern Musik.", "I like listening to music in the evening."),
                AnkommoVocabEntry("Kino", WordGender.DAS, "cinema", "Gehen wir heute ins Kino?", "Shall we go to the cinema today?")
            ),
            "In meiner Freizeit spiele ich gern Fußball und koche.", "In my free time I like to play soccer and cook.",
            "Was machst du gern am Wochenende?", "What do you like doing on the weekend?"
        ),
        spec(
            "A1_15", "A1-15", "Körper & Beim Arzt", "Body parts, feeling sick and describing simple pain",
            "wehtun • haben + Schmerzen", "Mein Kopf tut weh / Ich habe Fieber",
            "Use 'tut weh' for singular body parts and 'tun weh' for plural parts.",
            "Say 'Mein Bauch tut weh' — check singular vs plural.",
            Speaker.SARA, Speaker.ALI, WordVisualKey.MEDICAL_CROSS,
            listOf(
                AnkommoVocabEntry("Kopf", WordGender.DER, "head", "Mein Kopf tut seit gestern weh.", "My head has hurt since yesterday."),
                AnkommoVocabEntry("Fieber", WordGender.DAS, "fever", "Das Kind hat hohes Fieber.", "The child has a high fever."),
                AnkommoVocabEntry("Termin", WordGender.DER, "appointment", "Ich brauche einen Termin beim Arzt.", "I need a doctor's appointment."),
                AnkommoVocabEntry("Apotheke", WordGender.DIE, "pharmacy", "Die Apotheke ist gleich links.", "The pharmacy is just on the left.")
            ),
            "Ich habe Fieber und mein Hals tut weh.", "I have a fever and my throat hurts.",
            "Was fehlt Ihnen heute?", "What is bothering you today?"
        ),
        spec(
            "A1_16", "A1-16", "Termine vereinbaren & absagen", "Booking, moving and canceling appointments politely",
            "können + am/um", "Haben Sie am Montag Zeit?",
            "Use 'am' for weekdays/dates and 'um' for exact clock times.",
            "Do not say 'in Montag' — always 'am Montag'.",
            Speaker.HERR_WEBER, Speaker.SARA, WordVisualKey.PUNCTUAL_WATCH,
            listOf(
                AnkommoVocabEntry("Uhrzeit", WordGender.DIE, "time", "Welche Uhrzeit passt Ihnen?", "Which time suits you?"),
                AnkommoVocabEntry("Kalender", WordGender.DER, "calendar", "Ich schaue kurz in meinen Kalender.", "I will quickly check my calendar."),
                AnkommoVocabEntry("Woche", WordGender.DIE, "week", "Nächste Woche habe ich Zeit.", "Next week I have time."),
                AnkommoVocabEntry("Datum", WordGender.DAS, "date", "Bitte nennen Sie das Datum.", "Please state the date.")
            ),
            "Können wir den Termin auf Freitag um zehn verschieben?", "Can we move the appointment to Friday at ten?",
            "Wann haben Sie diese Woche Zeit?", "When are you free this week?"
        ),
        spec(
            "A1_17", "A1-17", "Bürgeramt & Anmeldung", "Registering your address and understanding official forms",
            "Imperativ (Sie) • Formular", "Bitte unterschreiben Sie hier.",
            "Polite requests put the verb first, followed directly by 'Sie'.",
            "Say 'Füllen Sie bitte aus' — keep separable prefixes at the end.",
            Speaker.HERR_WEBER, Speaker.ALI, WordVisualKey.WORK_EMAIL,
            listOf(
                AnkommoVocabEntry("Ausweis", WordGender.DER, "ID card", "Haben Sie Ihren Ausweis dabei?", "Do you have your ID with you?"),
                AnkommoVocabEntry("Formular", WordGender.DAS, "form", "Bitte füllen Sie das Formular aus.", "Please fill out the form."),
                AnkommoVocabEntry("Anmeldung", WordGender.DIE, "registration", "Die Anmeldung ist im Erdgeschoss.", "Registration is on the ground floor."),
                AnkommoVocabEntry("Unterschrift", WordGender.DIE, "signature", "Ihre Unterschrift fehlt noch.", "Your signature is still missing.")
            ),
            "Hier ist mein Reisepass für die Anmeldung.", "Here is my passport for registration.",
            "Welche Dokumente brauche ich für die Anmeldung?", "Which documents do I need for registration?"
        ),
        spec(
            "A1_18", "A1-18", "Post, Pakete & Bankkonto", "Sending parcels, opening a bank account and paying bills",
            "Dativ kurz • bei/zu", "Ich gehe zur Bank / zur Post",
            "Short forms: 'zu + der = zur', 'zu + dem = zum'.",
            "Use 'zur' before feminine nouns like die Bank and die Post.",
            Speaker.OMAR, Speaker.LENA, WordVisualKey.PRICE_TAG,
            listOf(
                AnkommoVocabEntry("Paket", WordGender.DAS, "parcel", "Ich möchte dieses Paket schicken.", "I would like to send this parcel."),
                AnkommoVocabEntry("Brief", WordGender.DER, "letter", "Der Brief braucht eine Briefmarke.", "The letter needs a stamp."),
                AnkommoVocabEntry("Konto", WordGender.DAS, "bank account", "Ich möchte ein Konto eröffnen.", "I want to open a bank account."),
                AnkommoVocabEntry("Karte", WordGender.DIE, "bank card", "Kann ich mit Karte bezahlen?", "Can I pay by card?")
            ),
            "Ich gehe zur Post und schicke ein Paket.", "I am going to the post office to send a parcel.",
            "Kann ich hier mit der Karte bezahlen?", "Can I pay here with my card?"
        ),
        spec(
            "A1_19", "A1-19", "Telefonieren & Kurze E-Mails", "Phone greetings, spelling names and short emails",
            "E-Mail-Struktur", "Sehr geehrte Damen und Herren, ...",
            "Formal German emails start with 'Sehr geehrte...' and end with 'Mit freundlichen Grüßen'.",
            "Always match formal 'Sie' with capitalized pronoun.",
            Speaker.SARA, Speaker.HERR_WEBER, WordVisualKey.WORK_EMAIL,
            listOf(
                AnkommoVocabEntry("Nummer", WordGender.DIE, "phone number", "Wie ist Ihre Telefonnummer?", "What is your phone number?"),
                AnkommoVocabEntry("Nachricht", WordGender.DIE, "message", "Bitte schreiben Sie eine Nachricht.", "Please write a message."),
                AnkommoVocabEntry("Adresse", WordGender.DIE, "address", "Meine Adresse ist Berliner Straße 5.", "My address is Berliner Straße 5."),
                AnkommoVocabEntry("Gruß", WordGender.DER, "greeting", "Viele Grüße aus München!", "Warm regards from Munich!")
            ),
            "Können Sie Ihren Namen bitte noch einmal buchstabieren?", "Can you please spell your name one more time?",
            "Wie lautet Ihre E-Mail-Adresse?", "What is your email address?"
        ),
        spec(
            "A1_20", "A1-20", "Freunde treffen & Einladungen", "Inviting friends, birthdays and accepting politely",
            "Personalpronomen Akk.", "Ich lade dich herzlich ein!",
            "Personal pronouns in Akkusativ: ich→mich, du→dich, er→ihn.",
            "Say 'Ich treffe dich morgen' — not 'Ich treffe du morgen'.",
            Speaker.LENA, Speaker.ALI, WordVisualKey.HOBBY_MEDIA,
            listOf(
                AnkommoVocabEntry("Einladung", WordGender.DIE, "invitation", "Vielen Dank für die Einladung!", "Thank you very much for the invitation!"),
                AnkommoVocabEntry("Geburtstag", WordGender.DER, "birthday", "Alles Gute zum Geburtstag!", "Happy birthday!"),
                AnkommoVocabEntry("Geschenk", WordGender.DAS, "gift", "Das Geschenk ist eine Überraschung.", "The gift is a surprise."),
                AnkommoVocabEntry("Party", WordGender.DIE, "party", "Die Party beginnt um acht Uhr.", "The party starts at eight o'clock.")
            ),
            "Ich lade dich am Samstag zu meinem Geburtstag ein.", "I invite you to my birthday on Saturday.",
            "Kommst du morgen zu meiner Party?", "Are you coming to my party tomorrow?"
        ),
        spec(
            "A1_21", "A1-21", "Verkehrsmittel & Reisen", "Buying train tickets, platforms and departure times",
            "mit + Dativ • fahren nach", "Ich fahre mit dem Zug nach Köln.",
            "Transport with 'mit' always takes Dativ: mit dem Bus, mit der U-Bahn.",
            "Say 'mit dem Zug' — never 'mit der Zug'.",
            Speaker.OMAR, Speaker.SARA, WordVisualKey.TRAIN_TRAVEL,
            listOf(
                AnkommoVocabEntry("Zug", WordGender.DER, "train", "Der Zug fährt pünktlich ab.", "The train departs on time."),
                AnkommoVocabEntry("Gleis", WordGender.DAS, "platform", "Der ICE fährt auf Gleis vier.", "The ICE leaves from platform four."),
                AnkommoVocabEntry("Abfahrt", WordGender.DIE, "departure", "Die Abfahrt ist um neun Uhr.", "Departure is at nine o'clock."),
                AnkommoVocabEntry("Koffer", WordGender.DER, "suitcase", "Mein Koffer ist ziemlich schwer.", "My suitcase is quite heavy.")
            ),
            "Ich fahre mit dem Zug nach Berlin und nehme meinen Koffer.", "I travel by train to Berlin and take my suitcase.",
            "Von welchem Gleis fährt der Zug ab?", "From which platform does the train depart?"
        ),
        spec(
            "A1_22", "A1-22", "Urlaub & Hotel buchen", "Reserving a hotel room, dates and vacation plans",
            "müssen / wollen", "Wir wollen im Sommer ans Meer fahren.",
            "Modal verbs take Position 2 while the action verb stays in infinitive at the end.",
            "Do not conjugate the final verb after 'wollen' or 'müssen'.",
            Speaker.ALI, Speaker.LENA, WordVisualKey.TRAIN_TRAVEL,
            listOf(
                AnkommoVocabEntry("Urlaub", WordGender.DER, "vacation", "Im August habe ich Urlaub.", "In August I am on vacation."),
                AnkommoVocabEntry("Hotel", WordGender.DAS, "hotel", "Das Hotel liegt sehr zentral.", "The hotel is very central."),
                AnkommoVocabEntry("Schlüssel", WordGender.DER, "key", "Hier ist Ihr Zimmerschlüssel.", "Here is your room key."),
                AnkommoVocabEntry("Strand", WordGender.DER, "beach", "Wir gehen jeden Tag an den Strand.", "We go to the beach every day.")
            ),
            "Wir möchten ein Doppelzimmer für zwei Nächte buchen.", "We would like to book a double room for two nights.",
            "Haben Sie noch ein freies Zimmer?", "Do you still have a free room?"
        ),
        spec(
            "A1_23", "A1-23", "Deutschkurs & Lernen", "Classroom expressions, asking for help and homework",
            "Fragen stellen", "Wie heißt das auf Deutsch?",
            "Repeat key classroom questions to stay inside German even when stuck.",
            "Say 'Wie spricht man das aus?' to check pronunciation.",
            Speaker.SARA, Speaker.BRUNO, WordVisualKey.BOOK_QUESTION,
            listOf(
                AnkommoVocabEntry("Buch", WordGender.DAS, "book", "Öffnen Sie das Buch auf Seite zehn.", "Open the book on page ten."),
                AnkommoVocabEntry("Übung", WordGender.DIE, "exercise", "Diese Übung ist leicht.", "This exercise is easy."),
                AnkommoVocabEntry("Wort", WordGender.DAS, "word", "Ich kenne dieses Wort noch nicht.", "I don't know this word yet."),
                AnkommoVocabEntry("Beispiel", WordGender.DAS, "example", "Können Sie ein Beispiel geben?", "Can you give an example?")
            ),
            "Können Sie das bitte langsamer wiederholen?", "Can you please repeat that more slowly?",
            "Wie sagt man dieses Wort auf Deutsch?", "How do you say this word in German?"
        ),
        spec(
            "A1_24", "A1-24", "Nachbarn & Hausordnung", "Apartment rules, recycling and polite requests to neighbors",
            "dürfen (Erlaubnis/Verbot)", "Hier darf man nicht laut sein.",
            "'nicht dürfen' means 'must not / not allowed', stronger than 'nicht müssen'.",
            "Say 'Man darf hier nicht rauchen' — not 'Man muss nicht rauchen'.",
            Speaker.HERR_WEBER, Speaker.OMAR, WordVisualKey.HOME_KEY,
            listOf(
                AnkommoVocabEntry("Nachbar", WordGender.DER, "neighbor", "Unser Nachbar ist sehr freundlich.", "Our neighbor is very friendly."),
                AnkommoVocabEntry("Müll", WordGender.DER, "trash", "Bitte trennen Sie den Müll.", "Please separate the trash."),
                AnkommoVocabEntry("Ruhe", WordGender.DIE, "quiet", "Ab 22 Uhr gilt Nachtruhe.", "Quiet hours begin at 10 p.m."),
                AnkommoVocabEntry("Haus", WordGender.DAS, "building/house", "Im Haus gibt es einen Aufzug.", "There is an elevator in the building.")
            ),
            "Nach zweiundzwanzig Uhr darf man keine laute Musik hören.", "After 10 p.m. one may not play loud music.",
            "Wo kann ich hier das Altpapier wegwerfen?", "Where can I throw away waste paper here?"
        ),
        spec(
            "A1_25", "A1-25", "Goethe/telc A1 Modelltest 1", "A1 Listening, Reading, Writing & Speaking practice set",
            "A1 Prüfungstraining • Hören & Lesen", "Kurze Nachricht = Gruß + Inhalt + Tschüss",
            "In A1 Writing, answer all 3 bullet points clearly with 25–35 words.",
            "Always check whether a task asks for formal 'Sie' or informal 'du'.",
            Speaker.SARA, Speaker.HERR_WEBER, WordVisualKey.BOOK_QUESTION,
            listOf(
                AnkommoVocabEntry("Prüfung", WordGender.DIE, "exam", "Die Prüfung hat vier Teile.", "The exam has four parts."),
                AnkommoVocabEntry("Antwort", WordGender.DIE, "answer", "Kreuzen Sie die richtige Antwort an.", "Tick the right answer."),
                AnkommoVocabEntry("Aufgabe", WordGender.DIE, "task", "Lesen Sie die Aufgabe genau.", "Read the task carefully."),
                AnkommoVocabEntry("Punkt", WordGender.DER, "point", "Vergessen Sie keinen Punkt.", "Don't forget any bullet point.")
            ),
            "Ich bereite mich gut auf die A1 Prüfung vor.", "I prepare well for the A1 exam.",
            "Welche drei Punkte stehen in der Schreibaufgabe?", "Which three points are in the writing task?",
            isMockExamCheckpoint = true
        ),
        spec(
            "A1_26", "A1-26", "Goethe/telc A1 Modelltest 2", "Final A1 full mock checkpoint before A2",
            "A1 Abschluss • Alle 4 Module", "Vorstellen + Bitten + Reagieren",
            "Introduce your name, age, city, job, languages and hobby smoothly in Part 1.",
            "Speak in complete sentences rather than single words in the oral exam.",
            Speaker.LENA, Speaker.OMAR, WordVisualKey.PUNCTUAL_WATCH,
            listOf(
                AnkommoVocabEntry("Beispiel", WordGender.DAS, "example", "Hier ist ein Beispiel für Sie.", "Here is an example for you."),
                AnkommoVocabEntry("Name", WordGender.DER, "name", "Mein Name ist Danial.", "My name is Danial."),
                AnkommoVocabEntry("Ziel", WordGender.DAS, "goal", "Mein Ziel ist das Zertifikat A1.", "My goal is the A1 certificate."),
                AnkommoVocabEntry("Erfolg", WordGender.DER, "success", "Viel Erfolg bei der Prüfung!", "Much success on the exam!")
            ),
            "Hallo, ich bin bereit für die A1 Abschlussprüfung!", "Hello, I am ready for the A1 final exam!",
            "Können Sie sich kurz vorstellen?", "Can you briefly introduce yourself?",
            isMockExamCheckpoint = true
        )
    )

    private fun spec(
        id: String, code: String, titleDe: String, subtitleEn: String, grammar: String,
        formula: String, ruleEn: String, mistakeEn: String,
        speaker: Speaker, partner: Speaker, visual: WordVisualKey,
        vocab: List<AnkommoVocabEntry>, keyDe: String, keyEn: String, qDe: String, qEn: String,
        isMockExamCheckpoint: Boolean = false
    ) = AnkommoTopicSpec(
        id = id, code = code, level = CefrLevel.A1, titleGerman = titleDe,
        subtitleEnglish = subtitleEn, grammarFocus = grammar,
        estimatedMinutes = if (isMockExamCheckpoint) 45 else 25,
        grammarFormula = formula, grammarRuleEnglish = ruleEn, grammarMistakeEnglish = mistakeEn,
        speaker = speaker, partnerSpeaker = partner, visualKey = visual, vocab = vocab,
        keySentenceDe = keyDe, keySentenceEn = keyEn, questionDe = qDe, questionEn = qEn,
        isMockExamCheckpoint = isMockExamCheckpoint
    )
}
