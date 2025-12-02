public class Main {
    public static void main(String[] args) {

        System.out.println("Quiz de Matemática");
        System.out.println("Aluno: Luigi Prudente Giani ");        System.out.println("Faculdade Alfredo Nasser - Unifan");
        System.out.println("---------------------------------------");

        int pontos = 0;
        Questao questao1 = new Questao();

        questao1.pergunta = "Quanto é 7 + 5?";
        questao1.opcaoA = "A) 10";
        questao1.opcaoB = "B) 11";
        questao1.opcaoC = "C) 12";
        questao1.opcaoD = "D) 13";
        questao1.opcaoE = "E) 14";
        questao1.correta = "C";

        questao1.escrevaQuestao();
        String resposta1 = questao1.leiaResposta();
        if (questao1.isCorreta(resposta1)) pontos++;

        Questao questao2 = new Questao();

        questao2.pergunta = "Quanto é 9 × 3?";
        questao2.opcaoA = "A) 18";
        questao2.opcaoB = "B) 27";
        questao2.opcaoC = "C) 24";
        questao2.opcaoD = "D) 21";
        questao2.opcaoE = "E) 30";
        questao2.correta = "B";

        questao2.escrevaQuestao();
        String resposta2 = questao2.leiaResposta();
        if (questao2.isCorreta(resposta2)) pontos++;

        Questao questao3 = new Questao();

        questao3.pergunta = "Quanto é 25 ÷ 5?";
        questao3.opcaoA = "A) 4";
        questao3.opcaoB = "B) 8";
        questao3.opcaoC = "C) 5";
        questao3.opcaoD = "D) 6";
        questao3.opcaoE = "E) 10";
        questao3.correta = "C";

        questao3.escrevaQuestao();
        String resposta3 = questao3.leiaResposta();
        if (questao3.isCorreta(resposta3)) pontos++;

        Questao questao4 = new Questao();

        questao4.pergunta = "Quanto é 6²?";
        questao4.opcaoA = "A) 36";
        questao4.opcaoB = "B) 12";
        questao4.opcaoC = "C) 18";
        questao4.opcaoD = "D) 24";
        questao4.opcaoE = "E) 30";
        questao4.correta = "A";

        questao4.escrevaQuestao();
        String resposta4 = questao4.leiaResposta();
        if (questao4.isCorreta(resposta4)) pontos++;

        Questao questao5 = new Questao();

        questao5.pergunta = "Quanto é a raiz quadrada de 81?";
        questao5.opcaoA = "A) 8";
        questao5.opcaoB = "B) 9";
        questao5.opcaoC = "C) 7";
        questao5.opcaoD = "D) 10";
        questao5.opcaoE = "E) 6";
        questao5.correta = "B";

        questao5.escrevaQuestao();
        String resposta5 = questao5.leiaResposta();
        if (questao5.isCorreta(resposta5)) pontos++;

        Questao questao6 = new Questao();

        questao6.pergunta = "Quanto é 15 + 27?";
        questao6.opcaoA = "A) 42";
        questao6.opcaoB = "B) 41";
        questao6.opcaoC = "C) 40";
        questao6.opcaoD = "D) 39";
        questao6.opcaoE = "E) 38";
        questao6.correta = "A";

        questao6.escrevaQuestao();
        String resposta6 = questao6.leiaResposta();
        if (questao6.isCorreta(resposta6)) pontos++;

        Questao questao7 = new Questao();

        questao7.pergunta = "Quanto é 12 × 4?";
        questao7.opcaoA = "A) 36";
        questao7.opcaoB = "B) 40";
        questao7.opcaoC = "C) 44";
        questao7.opcaoD = "D) 48";
        questao7.opcaoE = "E) 52";
        questao7.correta = "D";

        questao7.escrevaQuestao();
        String resposta7 = questao7.leiaResposta();
        if (questao7.isCorreta(resposta7)) pontos++;

        Questao questao8 = new Questao();

        questao8.pergunta = "Quanto é 100 ÷ 4?";
        questao8.opcaoA = "A) 20";
        questao8.opcaoB = "B) 25";
        questao8.opcaoC = "C) 30";
        questao8.opcaoD = "D) 15";
        questao8.opcaoE = "E) 10";
        questao8.correta = "B";

        questao8.escrevaQuestao();
        String resposta8 = questao8.leiaResposta();
        if (questao8.isCorreta(resposta8)) pontos++;

        Questao questao9 = new Questao();

        questao9.pergunta = "Quanto é 13 + 17?";
        questao9.opcaoA = "A) 20";
        questao9.opcaoB = "B) 25";
        questao9.opcaoC = "C) 30";
        questao9.opcaoD = "D) 28";
        questao9.opcaoE = "E) 32";
        questao9.correta = "C";

        questao9.escrevaQuestao();
        String resposta9 = questao9.leiaResposta();
        if (questao9.isCorreta(resposta9)) pontos++;

        Questao questao10 = new Questao();

        questao10.pergunta = "Quanto é 50% de 200?";
        questao10.opcaoA = "A) 50";
        questao10.opcaoB = "B) 75";
        questao10.opcaoC = "C) 80";
        questao10.opcaoD = "D) 100";
        questao10.opcaoE = "E) 120";
        questao10.correta = "D";

        questao10.escrevaQuestao();
        String resposta10 = questao10.leiaResposta();
        if (questao10.isCorreta(resposta10)) pontos++;

        Questao questao11 = new Questao();

        questao11.pergunta = "Quanto é 3³?";
        questao11.opcaoA = "A) 9";
        questao11.opcaoB = "B) 18";
        questao11.opcaoC = "C) 21";
        questao11.opcaoD = "D) 27";
        questao11.opcaoE = "E) 30";
        questao11.correta = "D";

        questao11.escrevaQuestao();
        String resposta11 = questao11.leiaResposta();
        if (questao11.isCorreta(resposta11)) pontos++;

        Questao questao12 = new Questao();

        questao12.pergunta = "Quanto é 60 ÷ 3?";
        questao12.opcaoA = "A) 15";
        questao12.opcaoB = "B) 18";
        questao12.opcaoC = "C) 20";
        questao12.opcaoD = "D) 25";
        questao12.opcaoE = "E) 30";
        questao12.correta = "C";

        questao12.escrevaQuestao();
        String resposta12 = questao12.leiaResposta();
        if (questao12.isCorreta(resposta12)) pontos++;

        Questao questao13 = new Questao();

        questao13.pergunta = "Quanto é 45 + 55?";
        questao13.opcaoA = "A) 90";
        questao13.opcaoB = "B) 95";
        questao13.opcaoC = "C) 100";
        questao13.opcaoD = "D) 105";
        questao13.opcaoE = "E) 110";
        questao13.correta = "C";

        questao13.escrevaQuestao();
        String resposta13 = questao13.leiaResposta();
        if (questao13.isCorreta(resposta13)) pontos++;

        Questao questao14 = new Questao();

        questao14.pergunta = "Quanto é 72 ÷ 8?";
        questao14.opcaoA = "A) 6";
        questao14.opcaoB = "B) 7";
        questao14.opcaoC = "C) 8";
        questao14.opcaoD = "D) 9";
        questao14.opcaoE = "E) 10";
        questao14.correta = "D";

        questao14.escrevaQuestao();
        String resposta14 = questao14.leiaResposta();
        if (questao14.isCorreta(resposta14)) pontos++;

        Questao questao15 = new Questao();

        questao15.pergunta = "Quanto é 5 × 9?";
        questao15.opcaoA = "A) 35";
        questao15.opcaoB = "B) 40";
        questao15.opcaoC = "C) 45";
        questao15.opcaoD = "D) 50";
        questao15.opcaoE = "E) 55";
        questao15.correta = "C";

        questao15.escrevaQuestao();
        String resposta15 = questao15.leiaResposta();
        if (questao15.isCorreta(resposta15)) pontos++;

        System.out.println("Parabéns, sua pontuação foi "+ pontos + " de 15 possíveis");

    }
}