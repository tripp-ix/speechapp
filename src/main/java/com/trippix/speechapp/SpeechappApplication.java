package com.trippix.speechapp;

import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.trippix.speechapp.data.SpeechRepository;
import com.trippix.speechapp.model.Speech;

@SpringBootApplication
public class SpeechappApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpeechappApplication.class, args);
	}

	// speeches
	@Bean
	public CommandLineRunner dataLoader(SpeechRepository repo) {
		return new CommandLineRunner() {
			@Override
			public void run(String... args) throws Exception {
				repo.save(new Speech(
						"I have a Dream",
						"Martin Luther King Jr.",
						Speech.Type.CIVIL_RIGHTS,
						LocalDate.of(1963, 8, 28),
						"MLKDream.mp3",
						true,
						"I am happy to join with you today in what will go down in history as the greatest demonstration for freedom in the history of our nation.\n"
								+ //
								"\n" + //
								"Five score years ago, a great American, in whose symbolic shadow we stand today, signed the Emancipation Proclamation. This momentous decree came as a great beacon light of hope to millions of Negro slaves who had been seared in the flames of withering injustice. It came as a joyous daybreak to end the long night of their captivity.\n"
								+ //
								"\n" + //
								"But one hundred years later, the Negro still is not free. One hundred years later, the life of the Negro is still sadly crippled by the manacles of segregation and the chains of discrimination. One hundred years later, the Negro lives on a lonely island of poverty in the midst of a vast ocean of material prosperity. One hundred years later, the Negro is still languished in the corners of American society and finds himself an exile in his own land. And so we've come here today to dramatize a shameful condition.\n"
								+ //
								"\n" + //
								"In a sense we've come to our nation's capital to cash a check. When the architects of our republic wrote the magnificent words of the Constitution and the Declaration of Independence, they were signing a promissory note to which every American was to fall heir. This note was a promise that all men, yes, black men as well as white men, would be guaranteed the \"unalienable Rights\" of \"Life, Liberty and the pursuit of Happiness.\" It is obvious today that America has defaulted on this promissory note, insofar as her citizens of color are concerned. Instead of honoring this sacred obligation, America has given the Negro people a bad check, a check which has come back marked \"insufficient funds.\"\n"
								+ //
								"\n" + //
								"But we refuse to believe that the bank of justice is bankrupt. We refuse to believe that there are insufficient funds in the great vaults of opportunity of this nation. And so, we've come to cash this check, a check that will give us upon demand the riches of freedom and the security of justice.\n"
								+ //
								"\n" + //
								"We have also come to this hallowed spot to remind America of the fierce urgency of Now. This is no time to engage in the luxury of cooling off or to take the tranquilizing drug of gradualism. Now is the time to make real the promises of democracy. Now is the time to rise from the dark and desolate valley of segregation to the sunlit path of racial justice. Now is the time to lift our nation from the quicksands of racial injustice to the solid rock of brotherhood. Now is the time to make justice a reality for all of God's children.\n"
								+ //
								"\n" + //
								"It would be fatal for the nation to overlook the urgency of the moment. This sweltering summer of the Negro's legitimate discontent will not pass until there is an invigorating autumn of freedom and equality. Nineteen sixty-three is not an end, but a beginning. And those who hope that the Negro needed to blow off steam and will now be content will have a rude awakening if the nation returns to business as usual. And there will be neither rest nor tranquility in America until the Negro is granted his citizenship rights. The whirlwinds of revolt will continue to shake the foundations of our nation until the bright day of justice emerges.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"But there is something that I must say to my people, who stand on the warm threshold which leads into the palace of justice: In the process of gaining our rightful place, we must not be guilty of wrongful deeds. Let us not seek to satisfy our thirst for freedom by drinking from the cup of bitterness and hatred. We must forever conduct our struggle on the high plane of dignity and discipline. We must not allow our creative protest to degenerate into physical violence. Again and again, we must rise to the majestic heights of meeting physical force with soul force.\n"
								+ //
								"\n" + //
								"The marvelous new militancy which has engulfed the Negro community must not lead us to a distrust of all white people, for many of our white brothers, as evidenced by their presence here today, have come to realize that their destiny is tied up with our destiny. And they have come to realize that their freedom is inextricably bound to our freedom.\n"
								+ //
								"\n" + //
								"We cannot walk alone.\n" + //
								"\n" + //
								"And as we walk, we must make the pledge that we shall always march ahead.\n" + //
								"\n" + //
								"We cannot turn back.\n" + //
								"\n" + //
								"There are those who are asking the devotees of civil rights, \"When will you be satisfied?\" We can never be satisfied as long as the Negro is the victim of the unspeakable horrors of police brutality. We can never be satisfied as long as our bodies, heavy with the fatigue of travel, cannot gain lodging in the motels of the highways and the hotels of the cities. **We cannot be satisfied as long as the negro's basic mobility is from a smaller ghetto to a larger one. We can never be satisfied as long as our children are stripped of their self-hood and robbed of their dignity by signs stating: \"For Whites Only.\"** We cannot be satisfied as long as a Negro in Mississippi cannot vote and a Negro in New York believes he has nothing for which to vote. No, no, we are not satisfied, and we will not be satisfied until \"justice rolls down like waters, and righteousness like a mighty stream.\"1\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"I am not unmindful that some of you have come here out of great trials and tribulations. Some of you have come fresh from narrow jail cells. And some of you have come from areas where your quest -- quest for freedom left you battered by the storms of persecution and staggered by the winds of police brutality. You have been the veterans of creative suffering. Continue to work with the faith that unearned suffering is redemptive. Go back to Mississippi, go back to Alabama, go back to South Carolina, go back to Georgia, go back to Louisiana, go back to the slums and ghettos of our northern cities, knowing that somehow this situation can and will be changed.\n"
								+ //
								"\n" + //
								"Let us not wallow in the valley of despair, I say to you today, my friends.\n" + //
								"\n" + //
								"And so even though we face the difficulties of today and tomorrow, I still have a dream. It is a dream deeply rooted in the American dream.\n"
								+ //
								"\n" + //
								"I have a dream that one day this nation will rise up and live out the true meaning of its creed: \"We hold these truths to be self-evident, that all men are created equal.\"\n"
								+ //
								"\n" + //
								"I have a dream that one day on the red hills of Georgia, the sons of former slaves and the sons of former slave owners will be able to sit down together at the table of brotherhood.\n"
								+ //
								"\n" + //
								"I have a dream that one day even the state of Mississippi, a state sweltering with the heat of injustice, sweltering with the heat of oppression, will be transformed into an oasis of freedom and justice.\n"
								+ //
								"\n" + //
								"I have a dream that my four little children will one day live in a nation where they will not be judged by the color of their skin but by the content of their character.\n"
								+ //
								"\n" + //
								"I have a dream today!\n" + //
								"\n" + //
								"I have a dream that one day, down in Alabama, with its vicious racists, with its governor having his lips dripping with the words of \"interposition\" and \"nullification\" -- one day right there in Alabama little black boys and black girls will be able to join hands with little white boys and white girls as sisters and brothers.\n"
								+ //
								"\n" + //
								"I have a dream today!\n" + //
								"\n" + //
								"I have a dream that one day every valley shall be exalted, and every hill and mountain shall be made low, the rough places will be made plain, and the crooked places will be made straight; \"and the glory of the Lord shall be revealed and all flesh shall see it together.\"2\n"
								+ //
								"\n" + //
								"This is our hope, and this is the faith that I go back to the South with.\n" + //
								"\n" + //
								"With this faith, we will be able to hew out of the mountain of despair a stone of hope. With this faith, we will be able to transform the jangling discords of our nation into a beautiful symphony of brotherhood. With this faith, we will be able to work together, to pray together, to struggle together, to go to jail together, to stand up for freedom together, knowing that we will be free one day.\n"
								+ //
								"\n" + //
								"And this will be the day -- this will be the day when all of God's children will be able to sing with new meaning:\n"
								+ //
								"\n" + //
								"My country 'tis of thee, sweet land of liberty, of thee I sing. Land where my fathers died, land of the Pilgrim's pride,    From every mountainside, let freedom ring!\n"
								+ //
								"\n" + //
								"And if America is to be a great nation, this must become true.\n" + //
								"\n" + //
								"And so let freedom ring from the prodigious hilltops of New Hampshire.\n" + //
								"\n" + //
								"Let freedom ring from the mighty mountains of New York.\n" + //
								"\n" + //
								"Let freedom ring from the heightening Alleghenies of Pennsylvania.\n" + //
								"\n" + //
								"Let freedom ring from the snow-capped Rockies of Colorado.\n" + //
								"\n" + //
								"Let freedom ring from the curvaceous slopes of California.\n" + //
								"\n" + //
								"But not only that:\n" + //
								"\n" + //
								"Let freedom ring from Stone Mountain of Georgia.\n" + //
								"\n" + //
								"Let freedom ring from Lookout Mountain of Tennessee.\n" + //
								"\n" + //
								"Let freedom ring from every hill and molehill of Mississippi.\n" + //
								"\n" + //
								"From every mountainside, let freedom ring.\n" + //
								"\n" + //
								"\n" + //
								"\n" + //
								"And when this happens, and when we allow freedom ring, when we let it ring from every village and every hamlet, from every state and every city, we will be able to speed up that day when all of God's children, black men and white men, Jews and Gentiles, Protestants and Catholics, will be able to join hands and sing in the words of the old Negro spiritual:\n"
								+ //
								"\n" + //
								"Free at last! Free at last!\n" + //
								"\n" + //
								"Thank God Almighty, we are free at last!3"));

				repo.save(new Speech(
						"The Ballad of the Bullet",
						"Malcom X",
						Speech.Type.CIVIL_RIGHTS,
						LocalDate.of(1964, 4, 12),
						"mx.mp3",
						true,
						"Mr. Moderator, Rev. Cleage, brothers and sisters and friends, and I see some enemies. [laughter, applause] In fact, I think we'd be fooling ourselves if we had an audience this large and didn't realize that there were some enemies present.\n"
								+ //
								"\n" + //
								"This afternoon we want to talk about the ballot or the bullet. The ballot or the bullet explains itself. But before we get into it, since this is the year of the ballot or the bullet, I would like to clarify some things that refer to me personally, concerning my own personal position.\n"
								+ //
								"\n" + //
								"I'm still a Muslim. That is, my religion is still Islam. [applause] My religion is still Islam. I still credit Mr. Muhammad for what I know and what I am. He's the one who opened my eyes. [applause] At present I am the minister of the newly founded Muslim Mosque Incorporated, which has its offices in the Theresa Hotel right in the heart of Harlem, that's the black belt in New York City. And when we realize that Adam Clayton Powell, is a Christian minister, he has Abyssinian Baptist Church, but at the same time he's more famous for his political struggling. And Dr. King is a Christian minister from Atlanta Georgia, or in Atlanta Georgia, but he's become more famous for being involved in the civil rights struggle. There's another in New York, Rev. Galamison, I don't know if you've heard of him out here, he's a Christian minister from Brooklyn, but has become famous for his fight against the segregated school system in Brooklyn. Rev. Cleage, right here, is a Christian minister, here in Detroit, he's head of the Freedom Now Party. All of these are Christian ministers [applause] …all of these are Christian ministers but they don't come to us as Christian ministers, they come to us as fighters in some other category.\n"
								+ //
								"\n" + //
								"I am a Muslim minister. The same as they are Christian ministers, I'm a Muslim minister. And I don't believe in fighting today on any one front, but on all fronts. [applause] In fact, I'm a Black Nationalist freedom fighter. [applause] Islam is my religion but I believe my religion is my personal business. [applause] It governs my personal life, my personal morals. And my religious philosophy is personal between me and the God in whom I believe, just as the religious philosophy of these others is between them and the God in whom they believe. And this is best this way. Were we to come out here discussing religion, we'd have too many differences from the out start and we could never get together.\n"
								+ //
								"\n" + //
								"So today, though Islam is my religious philosophy, my political, economic and social philosophy is black nationalism. You and I – [applause] As I say, if we bring up religion, we'll have differences, we'll have arguments, and we'll never be able to get together. But if we keep our religion at home, keep our religion in the closet, keep our religion between ourselves and our God, but when we come out here we have a fight that's common to all of us against a enemy who is common to all of us. [applause]\n"
								+ //
								"\n" + //
								"The political philosophy of black nationalism only means that the black man should control the politics and the politicians in his own community. The time when white people can come in our community and get us to vote for them so that they can be our political leaders and tell us what to do and what not to do is long gone. [applause]\n"
								+ //
								"\n" + //
								"By the same token, the time when that same white man, knowing that your eyes are too far open, can send another Negro in the community, and get you and me to support him, so that he can use him to lead us astray, those days are long gone too. [applause]\n"
								+ //
								"\n" + //
								"The political philosophy of black nationalism only means that if you and I are going to live in a black community – and that's where we're going to live, 'cause as soon as you move into one of their….soon as you move out of the black community into their community, it's mixed for a period of time, but they're gone and you're right there all by yourself again. [applause]\n"
								+ //
								"\n" + //
								"We must, we must understand the politics of our community and we must know what politics is supposed to produce. We must know what part politics play in our lives. And until we become politically mature, we will always be misled, led astray, or deceived or maneuvered into supporting someone politically who doesn't have the good of our community at heart. So the political philosophy of black nationalism only means that we will have to carry on a program, a political program, of reeducation – to open our people's eyes, make us become more politically conscious, politically mature. And then, we will – whenever we are ready to cast our ballot, that ballot will be cast for a man of the community, who has the good of the community at heart. [applause]\n"
								+ //
								"\n" + //
								"The economic philosophy of black nationalism only means that we should own and operate and control the economy of our community. You would never have found—you can't open up a black store in a white community. White man won't even patronize you. And he's not wrong. He got sense enough to look out for himself. It's you who don't have sense enough to look out for yourself. [applause]\n"
								+ //
								"\n" + //
								"The white man, the white man is too intelligent to let someone else come and gain control of the economy of his community. But you will let anybody come in and control the economy of your community, control the housing, control the education, control the jobs, control the businesses, under the pretext that you want to integrate. Nah, you're out of your mind. [applause]\n"
								+ //
								"\n" + //
								"The political … the economic philosophy of black nationalism only means that we have to become involved in a program of reeducation, to educate our people into the importance of knowing that when you spend your dollar out of the community in which you live, the community in which you spend your money becomes richer and richer, the community out of which you take your money becomes poorer and poorer. And because these Negroes, who have been misled, misguided, are breaking their necks to take their money and spend it with the Man, the Man is becoming richer and richer, and you're becoming poorer and poorer. And then what happens? The community in which you live becomes a slum. It becomes a ghetto. The conditions become rundown. And then you have the audacity to complain about poor housing in a rundown community, while you're running down yourselves when you take your dollar out. [applause]\n"
								+ //
								"\n" + //
								"And you and I are in a double trap because not only do we lose by taking our money someplace else and spending it, when we try and spend it in our own community we're trapped because we haven't had sense enough to set up stores and control the businesses of our community. The man who is controlling the stores in our community is a man who doesn't look like we do. He's a man who doesn't even live in the community. So you and I, even when we try and spend our money on the block where we live or the area where we live, we're spending it with a man who, when the sun goes down, takes that basket full of money in another part of the town. [applause]\n"
								+ //
								"\n" + //
								"So we're trapped, trapped, double-trapped, triple-trapped. Any way we go, we find that we're trapped. Any every kind of solution that someone comes up with is just another trap. But the political and economic philosophy of black nationalism…the economic philosophy of black nationalism shows our people the importance of setting up these little stores, and developing them and expanding them into larger operations. Woolworth didn't start out big like they are today; they started out with a dime store, and expanded, and expanded, and expanded until today they are all over the country and all over the world and they getting some of everybody's money.\n"
								+ //
								"\n" + //
								"Now this is what you and I – General Motors, the same way, it didn't start out like it is. It started out just a little rat-race type operation. And it expanded and it expanded until today it's where it is right now. And you and I have to make a start. And the best place to start is right in the community where we live. [applause]\n"
								+ //
								"\n" + //
								"So our people not only have to be reeducated to the importance of supporting black business, but the black man himself has to be made aware of the importance of going into business. And once you and I go into business, we own and operate at least the businesses in our community. What we will be doing is developing a situation, wherein, we will actually be able to create employment for the people in the community. And once you can create some employment in the community where you live, it will eliminate the necessity of you and me having to act ignorantly and disgracefully, boycotting and picketing some cracker someplace else trying to beg him for a job. [applause]\n"
								+ //
								"\n" + //
								"Anytime you have to rely upon your enemy for a job, you're in bad shape. [applause] When you — and he is your enemy. You wouldn't be in this country if some enemy hadn't kidnapped you and brought you here. [applause] On the other hand, some of you think you came here on the Mayflower. [laughter]\n"
								+ //
								"\n" + //
								"So as you can see, brothers and sisters, today – this afternoon it is not our intention to discuss religion. We're going to forget religion. If we bring up religion we'll be in an argument. And the best way to keep away from arguments and differences, as I said earlier, put your religion at home, in the closet, keep it between you and your God. Because if it hasn't done anything more for you than it has, you need to forget it anyway. [laughter, applause]\n"
								+ //
								"\n" + //
								"Whether you are a Christian or a Muslim or a nationalist, we all have the same problem. They don't hang you because you're a Baptist; they hang you 'cause you're black. [applause] They don't attack me because I'm a Muslim. They attack me 'cause I'm black. They attacked all of us for the same reason. All of us catch hell from the same enemy. We're all in the same bag, in the same boat.\n"
								+ //
								"\n" + //
								"We suffer political oppression, economic exploitation and social degradation. All of 'em from the same enemy. The government has failed us. You can't deny that. Any time you're living in the 20th century, 1964, and you walking around here singing \"We Shall Overcome,\" the government has failed you. [applause] This is part of what's wrong with you, you do too much singing. [laughter] Today it's time to stop singing and start swinging. [laughter, applause]\n"
								+ //
								"\n" + //
								"You can't sing up on freedom. But you can swing up on some freedom. [cheering] Cassius Clay can sing. But singing didn't help him to become the heavyweight champion of the world. Swinging helped him. [applause]\n"
								+ //
								"\n" + //
								"So this government has failed us. The government itself has failed us. And the white liberals who have been posing as our friends have failed us. And once we see that all of these other sources to which we've turned have failed, we stop turning to them and turn to ourselves. We need a self-help program, a do-it-yourself philosophy, a do-it-right-now philosophy, a it's-already-too-late philosophy. This is what you and I need to get with. And the only time – the only way we're going to solve our problem is with a self-help program. Before we can get a self-help program started, we have to have a self-help philosophy. Black nationalism is a self-help philosophy.\n"
								+ //
								"\n" + //
								"What's so good about it – you can stay right in the church where you are and still take black nationalism as your philosophy. You can stay in any kind of civic organization that you belong to and still take black nationalism as your philosophy. You can be an atheist and still take black nationalism as your philosophy. This is a philosophy that eliminates the necessity for division and argument, 'cause if you're black, you should be thinking black. And if you're black and you not thinking black at this late date, well, I'm sorry for you. [applause]\n"
								+ //
								"\n" + //
								"Once you change your philosophy, you change your thought pattern. Once you change your thought pattern you change your attitude. Once you change your attitude it changes your behavior pattern. And then you go on into some action. As long as you got a sit-down philosophy you'll have a sit-down thought pattern. And as long as you think that old sit-down thought, you'll be in some kind of sit-down action. They'll have you sitting in everywhere. [laughter]\n"
								+ //
								"\n" + //
								"It's not so good to refer to what you're going to do as a sit-in. That right there castrates you. Right there it brings you down. What goes with it? What – think of the image of someone sitting. An old woman can sit. An old man can sit. A chump can sit, a coward can sit, anything can sit. Well, you and I been sitting long enough and it's time for us today to start doing some standing and some fighting to back that up. [applause]\n"
								+ //
								"\n" + //
								"When we look at other parts of this Earth upon which we live, we find that black, brown, red and yellow people in Africa and Asia are getting their independence. They're not getting it by singing, 'We Shall Overcome.\" No, they're getting it through nationalism. It is nationalism that brought about the independence of the people in Asia. Every nation in Asia gained its independence through the philosophy of nationalism. Every nation on the African continent that has gotten its independence brought it about through the philosophy of nationalism. And it will take black nationalism to bring about the freedom of 22 million Afro-Americans, here in this country, where we have suffered colonialism for the past 400 years. [applause]\n"
								+ //
								"\n" + //
								"America is just as much a colonial power as England ever was. America is just as much a colonial power as France ever was. In fact, America is more so a colonial power than they, because she is a hypocritical colonial power behind it. [applause] What is 20th — what, what do you call second-class citizenship? Why, that's colonization. Second-class citizenship is nothing but 20th slavery. How you gonna to tell me you're a second-class citizen? They don't have second-class citizenship in any other government on this Earth. They just have slaves and people who are free! Well, this country is a hypocrite! They try and make you think they set you free by calling you a second-class citizen. No, you're nothing but a 20th century slave. [applause]\n"
								+ //
								"\n" + //
								"Just as it took nationalism to remove colonialism from Asia and Africa, it'll take black nationalism today to remove colonialism from the backs and the minds of twenty-two million Afro-Americans here in this country. And 1964 looks like it might be the year of the ballot or the bullet. [applause]\n"
								+ //
								"\n" + //
								"Why does it look like it might be the year of the ballot or the bullet? Because Negroes have listened to the trickery and the lies and the false promises of the white man now for too long, and they're fed up. They've become disenchanted. They've become disillusioned. They've become dissatisfied. And all of this has built up frustrations in the black community that makes the black community throughout America today more explosive than all of the atomic bombs the Russians can ever invent. Whenever you got a racial powder keg sitting in your lap, you're in more trouble than if you had an atomic powder keg sitting in your lap. When a racial powder keg goes off, it doesn't care who it knocks out the way. Understand this, it's dangerous.\n"
								+ //
								"\n" + //
								"And in 1964, this seems to be the year. Because what can the white man use, now, to fool us? After he put down that March on Washington – and you see all through that now, he tricked you, had you marching down to Washington. Had you marching back and forth between the feet of a dead man named Lincoln and another dead man named George Washington, singing, \"We Shall Overcome.\" [applause]\n"
								+ //
								"\n" + //
								"He made a chump out of you. He made a fool out of you. He made you think you were going somewhere and you end up going nowhere but between Lincoln and Washington. [laughter]\n"
								+ //
								"\n" + //
								"So today our people are disillusioned. They've become disenchanted. They've become dissatisfied. And in their frustrations they want action. And in 1964 you'll see this young black man, this new generation, asking for the ballot or the bullet. That old Uncle Tom action is outdated. The young generation don't want to hear anything about \"the odds are against us.\" What do we care about odds? [applause]\n"
								+ //
								"\n" + //
								"When this country here was first being founded, there were thirteen colonies. The whites were colonized. They were fed up with this taxation without representation. So some of them stood up and said, \"Liberty or death!\" I went to a white school over here in Mason, Michigan. The white man made the mistake of letting me read his history books. [laughter] He made the mistake of teaching me that Patrick Henry was a patriot, and George Washington – wasn't nothing non-violent about ol' Pat, or George Washington. \"Liberty or death\" is was what brought about the freedom of whites in this country from the English. [applause]\n"
								+ //
								"\n" + //
								"They didn't care about the odds. Why, they faced the wrath of the entire British Empire. And in those days, they used to say that the British Empire was so vast and so powerful that the sun would never set on it. This is how big it was, yet these thirteen little scrawny states, tired of taxation without representation, tired of being exploited and oppressed and degraded, told that big British Empire, \"Liberty or death.\" And here you have 22 million Afro-Americans, black people today, catching more hell than Patrick Henry ever saw. [applause]\n"
								+ //
								"\n" + //
								"And I'm here to tell you in case you don't know it – that you got a new, you got a new generation of black people in this country who don't care anything whatsoever about odds. They don't want to hear you ol' Uncle Tom, handkerchief-heads talking about the odds. No! [laughter, applause] This is a new generation. If they're going to draft these young black men, and send them over to Korea or to South Vietnam to face 800 million Chinese… [laughter, applause] If you're not afraid of those odds, you shouldn't be afraid of these odds. [applause]\n"
								+ //
								"\n" + //
								"Why is America – why does this loom to be such an explosive political year? Because this is the year of politics. This is the year when all of the white politicians are going to come into the Negro community. You never see them until election time. You can't find them until election time. [applause] They're going to come in with false promises. And as they make these false promises they're going to feed our frustrations, and this will only serve to make matters worse. I'm no politician. I'm not even a student of politics. I'm not a Republican, nor a Democrat, nor an American – and got sense enough to know it. [applause]\n"
								+ //
								"\n" + //
								"I'm one of the 22 million black victims of the Democrats. One of the 22 million black victims of the Republicans and one of the 22 million black victims of Americanism. [applause] And when I speak, I don't speak as a Democrat or a Republican, nor an American. I speak as a victim of America's so-called democracy. You and I have never seen democracy – all we've seen is hypocrisy. [applause]\n"
								+ //
								"\n" + //
								"When we open our eyes today and look around America, we see America not through the eyes of someone who has enjoyed the fruits of Americanism. We see America through the eyes of someone who has been the victim of Americanism. We don't see any American dream. We've experienced only the American nightmare. We haven't benefited from America's democracy. We've only suffered from America's hypocrisy. And the generation that's coming up now can see it. And are not afraid to say it. If you go to jail, so what? If you're black, you were born in jail. [applause]\n"
								+ //
								"\n" + //
								"If you black you were born in jail, in the North as well as the South. Stop talking about the South. As long as you south of the Canadian border, you South. [laughter, applause] Don't call Governor Wallace a Dixie governor, Romney is a Dixie Governor. [applause]\n"
								+ //
								"\n" + //
								"Twenty-two million black victims of Americanism are waking up and they are gaining a new political consciousness, becoming politically mature. And as they become – develop this political maturity, they're able to see the recent trends in these political elections. They see that the whites are so evenly divided that every time they vote, the race is so close they have to go back and count the votes all over again. Which means that any block, any minority that has a block of votes that stick together is in a strategic position. Either way you go, that's who gets it. You're in a position to determine who'll go to the White House and who'll stay in the doghouse. [laughter]\n"
								+ //
								"\n" + //
								"You're the one who has that power. You can keep Johnson in Washington D.C., or you can send him back to his Texas cotton patch. [applause] You're the one who sent Kennedy to Washington. You're the one who put the present Democratic administration in Washington, D.C. The whites were evenly divided. It was the fact that you threw 80 percent of your votes behind the Democrats that put the Democrats in the White House.\n"
								+ //
								"\n" + //
								"When you see this, you can see that the Negro vote is the key factor. And despite the fact that you are in a position to be the determining factor, what do you get out of it? The Democrats have been in Washington, D.C. only because of the Negro vote. They've been down there four years. And they're – all other legislation they wanted to bring up they've brought it up, and gotten it out of the way, and now they bring up you. And now they bring up you! You put them first and they put you last. Because you're a chump! [applause] A political chump.\n"
								+ //
								"\n" + //
								"In Washington, D.C., in the House of Representatives there are 257 who are Democrats. Only 177 are Republican. In the Senate there are 67 Democrats. Only 33 are Republicans. The party that you backed controls two-thirds of the House of Representatives and the Senate and still they can't keep their promise to you. 'Cause you're a chump. [applause]\n"
								+ //
								"\n" + //
								"Any time you throw your weight behind a political party that controls two-thirds of the government, and that party can't keep the promise that it made to you during election-time, and you're dumb enough to walk around continuing to identify yourself with that party, you're not only a chump but you're a traitor to your race. [applause]\n"
								+ //
								"\n" + //
								"What kind of alibi do come up with? They try and pass the buck to the Dixiecrats. Now, back during the days when you were blind, deaf and dumb, ignorant, politically immature, naturally you went along with that. But today, as your eyes come open, and you develop political maturity, you're able to see and think for yourself, and you can see that a Dixiecrat is nothing but a Democrat – in disguise. [applause]\n"
								+ //
								"\n" + //
								"You look at the structure of the government that controls this country, is controlled by 16 senatorial committees and 20 congressional committees. Of the 16 senatorial committees that run the government, 10 of them are in the hands of southern segregationists. Of the 20 congressional committees that run the government, 12 of them are in the hands of southern segregationists. And they're going to tell you and me that the South lost the war? [laughter, applause]\n"
								+ //
								"\n" + //
								"You, today, are in the hands of a government of segregationists. Racists, white supremacists, who belong to the Democratic party but disguise themselves as Dixiecrats. A Dixiecrat is nothing but a Democrat. Whoever runs the Democrats is also the father of the Dixiecrats. And the father of all of them is sitting in the White House. [applause] I say, and I'll say it again, you got a president who's nothing but a southern segregationist [applause] from the state of Texas. They'll lynch in Texas as quick as they'll lynch you in Mississippi. Only in Texas they lynch you with a Texas accent, in Mississippi they lynch you with a Mississippi accent. [cheering]\n"
								+ //
								"\n" + //
								"The first thing the cracker does when he comes in power, he takes all the Negro leaders and invites them for coffee. To show that he's all right. And those Uncle Toms can't pass up the coffee. [laughter, applause] They come away from the coffee table telling you and me that this man is all right [laughter]. 'Cause he's from the South and since he's from the South he can deal with the South. Look at the logic that they're using. What about Eastland? He's from the South. Why not make him the president? If Johnson is a good man 'cause he's from Texas, and being from Texas will enable him to deal with the South, Eastland can deal with the South better than Johnson! [laughter, applause]\n"
								+ //
								"\n" + //
								"Oh, I say you been misled. You been had. You been took. [laughter, applause] I was in Washington a couple of weeks ago while the senators were filibustering and I noticed in the back of the Senate a huge map, and on this map it showed the distribution of Negroes in America. And surprisingly, the same senators that were involved in the filibuster were from the states where there were the most Negroes. Why were they filibustering the civil rights legislation? Because the civil rights legislation is supposed to guarantee boarding rights to Negroes from those states. And those senators from those states know that if the Negroes in those states can vote, those senators are down the drain. [applause] The representatives of those states go down the drain.\n"
								+ //
								"\n" + //
								"And in the Constitution of this country it has a stipulation, wherein, whenever the rights, the voting rights of people in a certain district are violated, then the representative who's from that particular district, according to the Constitution, is supposed to be expelled from the Congress. Now, if this particular aspect of the Constitution was enforced, why, you wouldn't have a cracker in Washington, D.C. [applause]\n"
								+ //
								"\n" + //
								"But what would happen? When you expel the Dixiecrat, you're expelling the Democrat. When you destroy the power of the Dixiecrat, you are destroying the power of the Democratic Party. So how in the world can the Democratic Party in the South actually side with you, in sincerity, when all of its power is based in the South?\n"
								+ //
								"\n" + //
								"These Northern Democrats are in cahoots with the southern Democrats. [applause] They're playing a giant con game, a political con game. You know how it goes. One of 'em comes to you and make believe he's for you. And he's in cahoots with the other one that's not for you. Why? Because neither one of 'em is for you. But they got to make you go with one of 'em or the other.\n"
								+ //
								"\n" + //
								"So this is a con game, and this is what they've been doing with you and me all of these years. First thing, Johnson got off the plane when he become president, he ask, \"Where's Dickey?\" You know who Dickey is? Dickey is old southern cracker Richard Russell. Lookie here! Yes, Lyndon B. Johnson's best friend is the one who is a head, who's heading the forces that are filibustering civil rights legislation. You tell me how in the hell is he going to be Johnson's best friend? [applause] How can Johnson be his friend and your friend too? No, that man is too tricky. Especially if his friend is still ol' Dickey. [laughter, applause]\n"
								+ //
								"\n" + //
								"Whenever the Negroes keep the Democrats in power they're keeping the Dixiecrats in power. This is true! A vote for a Democrat is nothing but a vote for a Dixiecrat. I know you don't like me saying that. I'm not the kind of person who come here to say what you like. I'm going to tell you the truth whether you like it or not. [applause]\n"
								+ //
								"\n" + //
								"Up here in the North you have the same thing. The Democratic Party don't – they don't do it that way. They got a thing they call gerrymandering. They maneuver you out of power. Even though you can vote they fix it so you're voting for nobody. They got you going and coming. In the South they're outright political wolves, in the North they're political foxes. A fox and a wolf are both canine, both belong to the dog family. [laughter, applause] Now, you take your choice. You going to choose a northern dog or a southern dog? Because either dog you choose, I guarantee you, you'll still be in the doghouse.\n"
								+ //
								"\n" + //
								"This is why I say it's the ballot or the bullet. It's liberty or it's death. It's freedom for everybody or freedom for nobody. [applause] America today finds herself in a unique situation. Historically, revolutions are bloody, oh yes they are. They have never had a bloodless revolution. Or a non-violent revolution. That don't happen even in Hollywood [laughter] You don't have a revolution in which you love your enemy. And you don't have a revolution in which you are begging the system of exploitation to integrate you into it. Revolutions overturn systems. Revolutions destroy systems.\n"
								+ //
								"\n" + //
								"A revolution is bloody, but America is in a unique position. She's the only country in history, in the position actually to become involved in a bloodless revolution. The Russian Revolution was bloody, Chinese Revolution was bloody, French Revolution was bloody, Cuban Revolution was bloody. And there was nothing more bloody than the American Revolution. But today, this country can become involved in a revolution that won't take bloodshed. All she's got to do is give the black man in this country everything that's due him, everything. [applause]\n"
								+ //
								"\n" + //
								"I hope that the white man can see this. 'Cause if you don't see it you're finished. If you don't see it you're going to become involved in some action in which you don't have a chance. We don't care anything about your atomic bomb; it's useless, because other countries have atomic bombs. When two or three different countries have atomic bombs, nobody can use them. So it means that the white man today is without a weapon. If you want some action you've got to come on down to Earth, and there's more black people on Earth than there are white people. [applause]\n"
								+ //
								"\n" + //
								"I only got a couple more minutes. The white man can never win another war on the ground. His days of war – victory – his days of battleground victory are over. Can I prove it? Yes. Take all the action that's going on this Earth right now that he's involved in. Tell me where he's winning – nowhere. Why, some rice farmers, some rice farmers! Some rice-eaters ran him out of Korea, yes they ran him out of Korea. Rice-eaters, with nothing but gym shoes and a rifle and a bowl of rice, took him and his tanks and his napalm and all that other action he's supposed to have and ran him across the Yalu. Why? Because the day that he can win on the ground has passed.\n"
								+ //
								"\n" + //
								"Up in French Indochina, those little peasants, rice-growers, took on the might of the French army and ran all the Frenchmen, you remember Dien Bien Phu! The same thing happened in Algeria, in Africa. They didn't have anything but a rifle. The French had all these highly mechanized instruments of warfare. But they put some guerilla action on. And a white man can't fight a guerilla warfare. Guerilla action takes heart, take nerve, and he doesn't have that. [cheering] He's brave when he's got tanks. He's brave when he's got planes. He's brave when he's got bombs. He's brave when he's got a whole lot of company along with him. But you take that little man from Africa and Asia; turn him loose in the woods with a blade. A blade. [cheering] That's all he needs. All he needs is a blade. And when the sun comes down – goes down and it's dark, it's even-Stephen. [cheering]\n"
								+ //
								"\n" + //
								"So it's the, it's the ballot or the bullet. Today, our people can see that we're faced with a government conspiracy. This government has failed us. The senators who are filibustering concerning your and my rights, that's the government. Don't say it's southern senators, this is the government. This is a government filibuster. It's not a segregationist filibuster, it's a government filibuster. Any kind of activity that takes place on the floor of the Congress or the Senate, that's the government. Any kind of dilly-dallying, that's the government. Any kind of pussy-footing, that's the government. Any kind of act that's designed to delay or deprive you and me, right now, of getting full rights, that's the government that's responsible. And anytime you find the government involved in a conspiracy to violate the citizenship or the civil rights of a people in 1964, then you are wasting your time going to that government expecting redress. Instead you have to take that government to the world court and accuse it of genocide and all of the other crimes that it is guilty of today. [applause]\n"
								+ //
								"\n" + //
								"So those of us whose political and economic and social philosophy is black nationalism have become involved in the civil rights struggle. We have injected ourselves into the civil rights struggle. And we intend to expand it from the level of civil rights to the level of human rights. As long as you fight it on the level of civil rights, you're under Uncle Sam's jurisdiction. You're going to his court expecting him to correct the problem. He created the problem. He's the criminal! You don't take your case to the criminal, you take your criminal to court. [applause]\n"
								+ //
								"\n" + //
								"When the government of South Africa began to trample upon the human rights of the people of South Africa they were taken to the U.N. When the government of Portugal began to trample upon the rights of our brothers and sisters in Angola, it was taken before the U.N. Why, even the white man took the Hungarian question to the U.N. And just this week, Chief Justice Goldberg was crying over three million Jews in Russia, about their human rights – charging Russia with violating the U.N. Charter because of its mistreatment of the human rights of Jews in Russia. Now you tell me how can the plight of everybody on this Earth reach the halls of the United Nations and you have twenty-two million Afro-Americans whose churches are being bombed, whose little girls are being murdered, whose leaders are being shot down in broad daylight? Now you tell me why the leaders of this struggle have never taken [recording impaired ] [their case to the U.N.?]\n"
								+ //
								"\n" + //
								"So our next move is to take the entire civil rights struggle – problem – into the United Nations and let the world see that Uncle Sam is guilty of violating the human rights of 22 million Afro-Americans right down to the year of 1964 and still has the audacity or the nerve to stand up and represent himself as the leader of the free world? [cheering] Not only is he a crook, he's a hypocrite. Here he is standing up in front of other people, Uncle Sam, with the blood of your and mine mothers and fathers on his hands. With the blood dripping down his jaws like a bloody-jawed wolf. And still got the nerve to point his finger at other countries. In 1964 you can't even get civil rights legislation and this man has got the nerve to stand up and talk about South Africa or talk about Nazi Germany or talk about Portugal. No, no more days like those! [applause]\n"
								+ //
								"\n" + //
								"So I say in my conclusion, the only way we're going to solve it: we got to unite. We got to work together in unity and harmony. And black nationalism is the key. How we gonna overcome the tendency to be at each other's throats that always exists in our neighborhood? And the reason this tendency exists – the strategy of the white man has always been divide and conquer. He keeps us divided in order to conquer us. He tells you, I'm for separation and you for integration, and keep us fighting with each other. No, I'm not for separation and you're not for integration, what you and I are for is freedom. [applause] Only, you think that integration will get you freedom; I think that separation will get me freedom. We both got the same objective, we just got different ways of getting' at it. [applause]\n"
								+ //
								"\n" + //
								"So I studied this man, Billy Graham, who preaches white nationalism. That's what he preaches. [applause] I say, that's what he preaches. The whole church structure in this country is white nationalism, you go inside a white church – that's what they preaching, white nationalism. They got Jesus white, Mary white, God white, everybody white – that's white nationalism. [cheering]\n"
								+ //
								"\n" + //
								"So what he does – the way he circumvents the jealousy and envy that he ordinarily would incur among the heads of the church – whenever you go into an area where the church already is, you going to run into trouble. Because they got that thing, what you call it, syndicated … they got a syndicate just like the racketeers have. I'm going to say what's on my mind because the preachers already proved to you that they got a syndicate. [applause] And when you're out in the rackets, whenever you're getting in another man's territory, you know, they gang up on you. And that's the same way with you. You run into the same thing. So how Billy Graham gets around that, instead of going into somebody else's territory, like he going to start a new church, he doesn't try and start a church, he just goes in preaching Christ. And he says anybody who believe in him, you go wherever you find him.\n"
								+ //
								"\n" + //
								"So, this helps all the churches, and since it helps all the churches, they don't fight him. Well, we going to do the same thing, only our gospel is black nationalism. His gospel is white nationalism, our gospel is black nationalism. And the gospel of black nationalism, as I told you, means you should control your own, the politics of your community, the economy of your community, and all of the society in which you live should be under your control. And once you…feel that this philosophy will solve your problem, go join any church where that's preached. Don't join any church where white nationalism is preached. Why, you can go to a Negro church and be exposed to white nationalism. 'Cause when you are on – when you walk in a Negro church and see a white Jesus and a white Mary and some white angels, that Negro church is preaching white nationalism. [applause]\n"
								+ //
								"\n" + //
								"But, when you go to a church and you see the pastor of that church with a philosophy and a program that's designed to bring black people together and elevate black people, join that church. Join that church. If you see where the NAACP is preaching and practicing that which is designed to make black nationalism materialize, join the NAACP. Join any kind of organization – civic, religious, fraternal, political or otherwise that's based on lifting the black man up and making him master of his own community. [applause]"));

				repo.save(new Speech(
						"Pearl Harbor Address to the Nation",
						"Franklin D. Roosevelt",
						Speech.Type.WAR,
						LocalDate.of(1941, 12, 8),
						null,
						false,
						"Mr. Vice President, Mr. Speaker, Members of the Senate, and of the House of Representatives:\n"
								+ //
								"\n" + //
								"Yesterday, December 7th, 1941 -- a date which will live in infamy -- the United States of America was suddenly and deliberately attacked by naval and air forces of the Empire of Japan.\n"
								+ //
								"\n" + //
								"The United States was at peace with that nation and, at the solicitation of Japan, was still in conversation with its government and its emperor looking toward the maintenance of peace in the Pacific.\n"
								+ //
								"\n" + //
								"Indeed, one hour after Japanese air squadrons had commenced bombing in the American island of Oahu, the Japanese ambassador to the United States and his colleague delivered to our Secretary of State a formal reply to a recent American message. And while this reply stated that it seemed useless to continue the existing diplomatic negotiations, it contained no threat or hint of war or of armed attack.1\n"
								+ //
								"\n" + //
								"It will be recorded that the distance of Hawaii from Japan makes it obvious that the attack was deliberately planned many days or even weeks ago. During the intervening time, the Japanese government has deliberately sought to deceive the United States by false statements and expressions of hope for continued peace.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"The attack yesterday on the Hawaiian islands has caused severe damage to American naval and military forces. I regret to tell you that very many American lives have been lost. In addition, American ships have been reported torpedoed on the high seas between San Francisco and Honolulu.\n"
								+ //
								"\n" + //
								"Yesterday, the Japanese government also launched an attack against Malaya.\n" + //
								"\n" + //
								"Last night, Japanese forces attacked Hong Kong.\n" + //
								"\n" + //
								"Last night, Japanese forces attacked Guam.\n" + //
								"\n" + //
								"Last night, Japanese forces attacked the Philippine Islands.\n" + //
								"\n" + //
								"Last night, the Japanese attacked Wake Island.\n" + //
								"\n" + //
								"And this morning, the Japanese attacked Midway Island.\n" + //
								"\n" + //
								"Japan has, therefore, undertaken a surprise offensive extending throughout the Pacific area. The facts of yesterday and today speak for themselves. The people of the United States have already formed their opinions and well understand the implications to the very life and safety of our nation.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"As Commander in Chief of the Army and Navy, I have directed that all measures be taken for our defense. But always will our whole nation remember the character of the onslaught against us.\n"
								+ //
								"\n" + //
								"No matter how long it may take us to overcome this premeditated invasion, the American people in their righteous might will win through to absolute victory.\n"
								+ //
								"\n" + //
								"I believe that I interpret the will of the Congress and of the people when I assert that we will not only defend ourselves to the uttermost, but will make it very certain that this form of treachery shall never again endanger us.\n"
								+ //
								"\n" + //
								"Hostilities exist. There is no blinking at the fact that our people, our territory, and our interests are in grave danger.\n"
								+ //
								"\n" + //
								"With confidence in our armed forces, with the unbounding determination of our people, we will gain the inevitable triumph -- so help us God.\n"
								+ //
								"\n" + //
								"I ask that the Congress declare that since the unprovoked and dastardly attack by Japan on Sunday, December 7th, 1941, a state of war has existed between the United States and the Japanese empire."));

				repo.save(new Speech(
						"Presidential Inaugural Address",
						"John F. Kennedy",
						Speech.Type.POLITICS,
						LocalDate.of(1961, 01, 20),
						"jfkinaugural.mp3",
						true,
						"Vice President Johnson, Mr. Speaker, Mr. Chief Justice, President Eisenhower, Vice President Nixon, President Truman, reverend clergy, fellow citizens:\n"
								+ //
								"\n" + //
								"We observe today not a victory of party, but a celebration of freedom -- symbolizing an end, as well as a beginning -- signifying renewal, as well as change. For I have sworn before you and Almighty God the same solemn oath our forebears prescribed nearly a century and three-quarters ago.\n"
								+ //
								"\n" + //
								"The world is very different now. For man holds in his mortal hands the power to abolish all forms of human poverty and all forms of human life. And yet the same revolutionary beliefs for which our forebears fought are still at issue around the globe -- the belief that the rights of man come not from the generosity of the state, but from the hand of God.\n"
								+ //
								"\n" + //
								"We dare not forget today that we are the heirs of that first revolution.\n" + //
								"\n" + //
								"Let the word go forth from this time and place, to friend and foe alike, that the torch has been passed to a new generation of Americans -- born in this century, tempered by war, disciplined by a hard and bitter peace, proud of our ancient heritage, and unwilling to witness or permit the slow undoing of those human rights to which this nation has always been committed, and to which we are committed today at home and around the world.\n"
								+ //
								"\n" + //
								"Let every nation know, whether it wishes us well or ill, that we shall pay any price, bear any burden, meet any hardship, support any friend, oppose any foe, to assure the survival and the success of liberty.\n"
								+ //
								"\n" + //
								"This much we pledge -- and more.\n" + //
								"\n" + //
								"To those old allies whose cultural and spiritual origins we share, we pledge the loyalty of faithful friends. United there is little we cannot do in a host of cooperative ventures. Divided there is little we can do -- for we dare not meet a powerful challenge at odds and split asunder.\n"
								+ //
								"\n" + //
								"To those new states whom we welcome to the ranks of the free, we pledge our word that one form of colonial control shall not have passed away merely to be replaced by a far more iron tyranny. We shall not always expect to find them supporting our view. But we shall always hope to find them strongly supporting their own freedom -- and to remember that, in the past, those who foolishly sought power by riding the back of the tiger ended up inside.\n"
								+ //
								"\n" + //
								"To those people in the huts and villages of half the globe struggling to break the bonds of mass misery, we pledge our best efforts to help them help themselves, for whatever period is required -- not because the Communists may be doing it, not because we seek their votes, but because it is right. If a free society cannot help the many who are poor, it cannot save the few who are rich.\n"
								+ //
								"\n" + //
								"To our sister republics south of our border, we offer a special pledge: to convert our good words into good deeds, in a new alliance for progress, to assist free men and free governments in casting off the chains of poverty. But this peaceful revolution of hope cannot become the prey of hostile powers. Let all our neighbors know that we shall join with them to oppose aggression or subversion anywhere in the Americas. And let every other power know that this hemisphere intends to remain the master of its own house.\n"
								+ //
								"\n" + //
								"To that world assembly of sovereign states, the United Nations, our last best hope in an age where the instruments of war have far outpaced the instruments of peace, we renew our pledge of support -- to prevent it from becoming merely a forum for invective, to strengthen its shield of the new and the weak, and to enlarge the area in which its writ may run.\n"
								+ //
								"\n" + //
								"Finally, to those nations who would make themselves our adversary, we offer not a pledge but a request: that both sides begin anew the quest for peace, before the dark powers of destruction unleashed by science engulf all humanity in planned or accidental self-destruction.\n"
								+ //
								"\n" + //
								"We dare not tempt them with weakness. For only when our arms are sufficient beyond doubt can we be certain beyond doubt that they will never be employed.\n"
								+ //
								"\n" + //
								"But neither can two great and powerful groups of nations take comfort from our present course -- both sides overburdened by the cost of modern weapons, both rightly alarmed by the steady spread of the deadly atom, yet both racing to alter that uncertain balance of terror that stays the hand of mankind's final war.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"So let us begin anew -- remembering on both sides that civility is not a sign of weakness, and sincerity is always subject to proof. Let us never negotiate out of fear, but let us never fear to negotiate.\n"
								+ //
								"\n" + //
								"Let both sides explore what problems unite us instead of belaboring those problems which divide us.\n"
								+ //
								"\n" + //
								"Let both sides, for the first time, formulate serious and precise proposals for the inspection and control of arms, and bring the absolute power to destroy other nations under the absolute control of all nations.\n"
								+ //
								"\n" + //
								"Let both sides seek to invoke the wonders of science instead of its terrors. Together let us explore the stars, conquer the deserts, eradicate disease, tap the ocean depths, and encourage the arts and commerce.\n"
								+ //
								"\n" + //
								"Let both sides unite to heed, in all corners of the earth, the command of Isaiah -- to \"undo the heavy burdens, and [to] let the oppressed go free.\"¹\n"
								+ //
								"\n" + //
								"And, if a beachhead of cooperation may push back the jungle of suspicion, let both sides join in creating a new endeavor -- not a new balance of power, but a new world of law -- where the strong are just, and the weak secure, and the peace preserved.\n"
								+ //
								"\n" + //
								"All this will not be finished in the first one hundred days. Nor will it be finished in the first one thousand days; nor in the life of this Administration; nor even perhaps in our lifetime on this planet. But let us begin.\n"
								+ //
								"\n" + //
								"In your hands, my fellow citizens, more than mine, will rest the final success or failure of our course. Since this country was founded, each generation of Americans has been summoned to give testimony to its national loyalty. The graves of young Americans who answered the call to service surround the globe.\n"
								+ //
								"\n" + //
								"Now the trumpet summons us again -- not as a call to bear arms, though arms we need -- not as a call to battle, though embattled we are -- but a call to bear the burden of a long twilight struggle, year in and year out, \"rejoicing in hope; patient in tribulation,\"² a struggle against the common enemies of man: tyranny, poverty, disease, and war itself.\n"
								+ //
								"\n" + //
								"Can we forge against these enemies a grand and global alliance, North and South, East and West, that can assure a more fruitful life for all mankind? Will you join in that historic effort?\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"In the long history of the world, only a few generations have been granted the role of defending freedom in its hour of maximum danger. I do not shrink from this responsibility -- I welcome it. I do not believe that any of us would exchange places with any other people or any other generation. The energy, the faith, the devotion which we bring to this endeavor will light our country and all who serve it. And the glow from that fire can truly light the world.\n"
								+ //
								"\n" + //
								"And so, my fellow Americans, ask not what your country can do for you; ask what you can do for your country.\n"
								+ //
								"\n" + //
								"My fellow citizens of the world, ask not what America will do for you, but what together we can do for the freedom of man.\n"
								+ //
								"\n" + //
								"Finally, whether you are citizens of America or citizens of the world, ask of us here the same high standards of strength and sacrifice which we ask of you. With a good conscience our only sure reward, with history the final judge of our deeds, let us go forth to lead the land we love, asking His blessing and His help, but knowing that here on earth God's work must truly be our own."));

				repo.save(new Speech(
						"Space Shuttle 'Challenger' Tragedy Address",
						"Ronald Raegan",
						Speech.Type.POLITICS,
						LocalDate.of(1986, 01, 28),
						"ronaldraeganchallenger.mp3",
						true,
						"Ladies and Gentlemen, I'd planned to speak to you tonight to report on the state of the Union, but the events of earlier today have led me to change those plans. Today is a day for mourning and remembering. Nancy and I are pained to the core by the tragedy of the Shuttle Challenger. We know we share this pain with all of the people of our country. This is truly a national loss.\n"
								+ //
								"\n" + //
								"Nineteen years ago, almost to the day, we lost three astronauts in a terrible accident on the ground. But we've never lost an astronaut in flight. We've never had a tragedy like this.\n"
								+ //
								"\n" + //
								"And perhaps we've forgotten the courage it took for the crew of the shuttle. But they, the Challenger Seven, were aware of the dangers, but overcame them and did their jobs brilliantly. We mourn seven heroes: Michael Smith, Dick Scobee, Judith Resnik, Ronald McNair, Ellison Onizuka, Gregory Jarvis, and Christa McAuliffe.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								"\n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								"\n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								" \n" + //
								"\n" + //
								"\n" + //
								" \t \n" + //
								"\n" + //
								"\n" + //
								"We mourn their loss as a nation together.\n" + //
								"\n" + //
								"For the families of the seven, we cannot bear, as you do, the full impact of this tragedy. But we feel the loss, and we're thinking about you so very much. Your loved ones were daring and brave, and they had that special grace, that special spirit that says, \"Give me a challenge, and I'll meet it with joy.\" They had a hunger to explore the universe and discover its truths. They wished to serve, and they did. They served all of us.\n"
								+ //
								"\n" + //
								"We've grown used to wonders in this century. It's hard to dazzle us. But for twenty-five years the United States space program has been doing just that. We've grown used to the idea of space, and, perhaps we forget that we've only just begun. We're still pioneers. They, the members of the Challenger crew, were pioneers.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"And I want to say something to the schoolchildren of America who were watching the live coverage of the shuttle's take-off. I know it's hard to understand, but sometimes painful things like this happen. It's all part of the process of exploration and discovery. It's all part of taking a chance and expanding man's horizons. The future doesn't belong to the fainthearted; it belongs to the brave. The Challenger crew was pulling us into the future, and we'll continue to follow them.\n"
								+ //
								"\n" + //
								"I've always had great faith in and respect for our space program. And what happened today does nothing to diminish it. We don't hide our space program. We don't keep secrets and cover things up. We do it all up front and in public. That's the way freedom is, and we wouldn't change it for a minute.\n"
								+ //
								"\n" + //
								"We'll continue our quest in space. There will be more shuttle flights and more shuttle crews and, yes, more volunteers, more civilians, more teachers in space. Nothing ends here; our hopes and our journeys continue.\n"
								+ //
								"\n" + //
								"\n" + //
								"\n" + //
								"I want to add that I wish I could talk to every man and woman who works for NASA, or who worked on this mission and tell them: \"Your dedication and professionalism have moved and impressed us for decades. And we know of your anguish. We share it.\"\n"
								+ //
								"\n" + //
								"There's a coincidence today. On this day three hundred and ninety years ago, the great explorer Sir Francis Drake died aboard ship off the coast of Panama. In his lifetime the great frontiers were the oceans, and a historian later said, \"He lived by the sea, died on it, and was buried in it.\" Well, today, we can say of the Challenger crew: Their dedication was, like Drake's, complete.\n"
								+ //
								"\n" + //
								"The crew of the Space Shuttle Challenger honored us by the manner in which they lived their lives. We will never forget them, nor the last time we saw them, this morning, as they prepared for their journey and waved goodbye and \"slipped the surly bonds of earth\" to \"touch the face of God.\"1\n"
								+ //
								"\n" + //
								"Thank you."));
			}
		};
	}

}
