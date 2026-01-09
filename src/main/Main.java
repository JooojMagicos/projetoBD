package main;

import db.DirectorQuerys;
import db.Execs;
import db.actorQuerys;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    JComboBox<String> procBox;
    JTextField[] params = new JTextField[4];
    JLabel[] labels = new JLabel[4];
    JTextArea output;

    public Main() {
        setTitle("DeisIMDB Procedures");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        procBox = new JComboBox<>(new String[]{
                "COUNT_MOVIES_MONTH_YEAR",
                "COUNT_MOVIES_DIRECTOR",
                "COUNT_ACTORS_IN_2_YEARS",
                "COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS",
                "GET_MOVIES_ACTOR_YEAR",
                "GET_MOVIES_WITH_ACTOR_CONTAINING",
                "GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING",
                "GET_ACTORS_BY_DIRECTOR",
                "TOP_MONTH_MOVIE_COUNT",
                "TOP_VOTED_ACTORS",
                "TOP_MOVIES_WITH_MORE_GENDER",
                "TOP_MOVIES_WITH_GENDER_BIAS"
        });

        JPanel top = new JPanel(new GridLayout(3, 5, 5, 5));
        top.add(new JLabel("Procedure:"));
        top.add(procBox);

        for (int i = 0; i < 4; i++) {
            labels[i] = new JLabel("Param " + (i + 1));
            params[i] = new JTextField(10);
            top.add(labels[i]);
            top.add(params[i]);
        }

        JButton execBtn = new JButton("Executar");
        top.add(execBtn);

        output = new JTextArea();
        output.setEditable(false);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        procBox.addActionListener(e -> updateFields());
        execBtn.addActionListener(e -> executeProc());
        add(new PeoplePanel());
        updateFields();
    }

    private void updateFields() {
        String p = (String) procBox.getSelectedItem();

        hideAll();

        switch (p) {
            case "COUNT_MOVIES_MONTH_YEAR" -> show(2, "Mês", "Ano");
            case "COUNT_MOVIES_DIRECTOR" -> show(1, "Nome Diretor");
            case "COUNT_ACTORS_IN_2_YEARS" -> show(2, "Ano início", "Ano fim");
            case "COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS" -> show(4, "Ano início", "Ano fim", "Min Atores", "Max Atores");
            case "GET_MOVIES_ACTOR_YEAR" -> show(2, "Ano", "Nome Ator");
            case "GET_MOVIES_WITH_ACTOR_CONTAINING" -> show(1, "Texto Nome");
            case "GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING" -> show(1, "Texto Filme");
            case "GET_ACTORS_BY_DIRECTOR" -> show(2, "Min Filmes", "Nome Diretor");
            case "TOP_MONTH_MOVIE_COUNT" -> show(1, "Ano");
            case "TOP_VOTED_ACTORS" -> show(2, "Top N", "Ano");
            case "TOP_MOVIES_WITH_MORE_GENDER" -> show(3, "Top N", "Ano", "Género (M/F)");
            case "TOP_MOVIES_WITH_GENDER_BIAS" -> show(2, "Top N", "Ano");
        }
    }

    private void hideAll() {
        for (int i = 0; i < 4; i++) {
            labels[i].setVisible(false);
            params[i].setVisible(false);
        }
    }

    private void show(int n, String... names) {
        for (int i = 0; i < n; i++) {
            labels[i].setText(names[i]);
            labels[i].setVisible(true);
            params[i].setVisible(true);
        }
    }

    private void executeProc() {
        try {
            String p = (String) procBox.getSelectedItem();
            String res = "";

            switch (p) {
                case "COUNT_MOVIES_MONTH_YEAR" ->
                        res = Execs.countMoviesMonthYear(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()));

                case "COUNT_MOVIES_DIRECTOR" ->
                        res = Execs.countMoviesDirector(params[0].getText());

                case "COUNT_ACTORS_IN_2_YEARS" ->
                        res = Execs.countActorsIn2Years(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()));

                case "COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS" ->
                        res = Execs.countMoviesBetweenYearsActors(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()),
                                Integer.parseInt(params[2].getText()),
                                Integer.parseInt(params[3].getText()));

                case "GET_MOVIES_ACTOR_YEAR" ->
                        res = Execs.getMoviesActorYear(
                                Integer.parseInt(params[0].getText()),
                                params[1].getText());

                case "GET_MOVIES_WITH_ACTOR_CONTAINING" ->
                        res = Execs.getMoviesWithActorContaining(params[0].getText());

                case "GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING" ->
                        res = Execs.getTop4YearsMoviesContaining(params[0].getText());

                case "GET_ACTORS_BY_DIRECTOR" ->
                        res = Execs.getActorsByDirector(
                                Integer.parseInt(params[0].getText()),
                                params[1].getText());

                case "TOP_MONTH_MOVIE_COUNT" ->
                        res = Execs.topMonthMovieCount(Integer.parseInt(params[0].getText()));

                case "TOP_VOTED_ACTORS" ->
                        res = Execs.topVotedActors(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()));

                case "TOP_MOVIES_WITH_MORE_GENDER" ->
                        res = Execs.topMoviesWithMoreGender(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()),
                                params[2].getText());

                case "TOP_MOVIES_WITH_GENDER_BIAS" ->
                        res = Execs.topMoviesWithGenderBias(
                                Integer.parseInt(params[0].getText()),
                                Integer.parseInt(params[1].getText()));
            }

            output.setText(res);

        } catch (Exception ex) {
            output.setText("Erro: " + ex.getMessage());
        }
        class PeoplePanel extends JPanel {

            JTextField actorId, actorName, actorGender;
            JTextField directorId, directorName;

            public PeoplePanel() {
                setLayout(new BorderLayout());

                JPanel panel = new JPanel(new GridLayout(2, 1));

                // ---------- ATORES ----------
                JPanel actorPanel = new JPanel(new GridLayout(4, 2, 5, 5));
                actorPanel.setBorder(BorderFactory.createTitledBorder("Atores"));

                actorId = new JTextField();
                actorName = new JTextField();
                actorGender = new JTextField();

                JButton addActorBtn = new JButton("Adicionar Ator");
                JButton delActorBtn = new JButton("Apagar Ator");

                actorPanel.add(new JLabel("ID:"));
                actorPanel.add(actorId);
                actorPanel.add(new JLabel("Nome:"));
                actorPanel.add(actorName);
                actorPanel.add(new JLabel("Género (M/F):"));
                actorPanel.add(actorGender);
                actorPanel.add(addActorBtn);
                actorPanel.add(delActorBtn);

                // ---------- DIRETORES ----------
                JPanel directorPanel = new JPanel(new GridLayout(3, 2, 5, 5));
                directorPanel.setBorder(BorderFactory.createTitledBorder("Diretores"));

                directorId = new JTextField();
                directorName = new JTextField();

                JButton addDirectorBtn = new JButton("Adicionar Diretor");
                JButton delDirectorBtn = new JButton("Apagar Diretor");

                directorPanel.add(new JLabel("ID:"));
                directorPanel.add(directorId);
                directorPanel.add(new JLabel("Nome:"));
                directorPanel.add(directorName);
                directorPanel.add(addDirectorBtn);
                directorPanel.add(delDirectorBtn);

                panel.add(actorPanel);
                panel.add(directorPanel);

                add(panel, BorderLayout.NORTH);

                output = new JTextArea(8, 80);
                output.setEditable(false);
                add(new JScrollPane(output), BorderLayout.CENTER);

                // Eventos
                addActorBtn.addActionListener(e -> addActor());
                delActorBtn.addActionListener(e -> deleteActor());
                addDirectorBtn.addActionListener(e -> addDirector());
                delDirectorBtn.addActionListener(e -> deleteDirector());
            }

            private void addActor() {
                try {
                    int id = Integer.parseInt(actorId.getText());
                    String name = actorName.getText();
                    char gender = actorGender.getText().toUpperCase().charAt(0);

                    actorQuerys.addActor(id, name, gender);
                    output.setText("Ator adicionado com sucesso!");

                } catch (Exception ex) {
                    output.setText("Erro: " + ex.getMessage());
                }
            }

            private void deleteActor() {
                try {
                    int id = Integer.parseInt(actorId.getText());
                    actorQuerys.deleteActor(id);
                    output.setText("Ator apagado com sucesso!");
                } catch (Exception ex) {
                    output.setText("Erro: " + ex.getMessage());
                }
            }

            private void addDirector() {
                try {
                    int id = Integer.parseInt(directorId.getText());
                    String name = directorName.getText();

                    DirectorQuerys.addDirector(id, name);
                    output.setText("Diretor adicionado com sucesso!");

                } catch (Exception ex) {
                    output.setText("Erro: " + ex.getMessage());
                }
            }

            private void deleteDirector() {
                try {
                    int id = Integer.parseInt(directorId.getText());
                    DirectorQuerys.deleteDirector(id);
                    output.setText("Diretor apagado com sucesso!");
                } catch (Exception ex) {
                    output.setText("Erro: " + ex.getMessage());
                }
            }
        }
    }

    class PeoplePanel extends JPanel {

        JTextField actorId, actorName, actorGender;
        JTextField directorId, directorName;

        public PeoplePanel() {
            setLayout(new BorderLayout());

            JPanel panel = new JPanel(new GridLayout(2, 1));

            // ---------- ATORES ----------
            JPanel actorPanel = new JPanel(new GridLayout(4, 2, 5, 5));
            actorPanel.setBorder(BorderFactory.createTitledBorder("Atores"));

            actorId = new JTextField();
            actorName = new JTextField();
            actorGender = new JTextField();

            JButton addActorBtn = new JButton("Adicionar Ator");
            JButton delActorBtn = new JButton("Apagar Ator");

            actorPanel.add(new JLabel("ID:"));
            actorPanel.add(actorId);
            actorPanel.add(new JLabel("Nome:"));
            actorPanel.add(actorName);
            actorPanel.add(new JLabel("Género (M/F):"));
            actorPanel.add(actorGender);
            actorPanel.add(addActorBtn);
            actorPanel.add(delActorBtn);

            // ---------- DIRETORES ----------
            JPanel directorPanel = new JPanel(new GridLayout(3, 2, 5, 5));
            directorPanel.setBorder(BorderFactory.createTitledBorder("Diretores"));

            directorId = new JTextField();
            directorName = new JTextField();

            JButton addDirectorBtn = new JButton("Adicionar Diretor");
            JButton delDirectorBtn = new JButton("Apagar Diretor");

            directorPanel.add(new JLabel("ID:"));
            directorPanel.add(directorId);
            directorPanel.add(new JLabel("Nome:"));
            directorPanel.add(directorName);
            directorPanel.add(addDirectorBtn);
            directorPanel.add(delDirectorBtn);

            panel.add(actorPanel);
            panel.add(directorPanel);

            add(panel, BorderLayout.NORTH);

            output = new JTextArea(8, 80);
            output.setEditable(false);
            add(new JScrollPane(output), BorderLayout.CENTER);

            // Eventos
            addActorBtn.addActionListener(e -> addActor());
            delActorBtn.addActionListener(e -> deleteActor());
            addDirectorBtn.addActionListener(e -> addDirector());
            delDirectorBtn.addActionListener(e -> deleteDirector());
        }

        private void addActor() {
            try {
                int id = Integer.parseInt(actorId.getText());
                String name = actorName.getText();
                char gender = actorGender.getText().toUpperCase().charAt(0);

                actorQuerys.addActor(id, name, gender);
                output.setText("Ator adicionado com sucesso!");

            } catch (Exception ex) {
                output.setText("Erro: " + ex.getMessage());
            }
        }

        private void deleteActor() {
            try {
                int id = Integer.parseInt(actorId.getText());
                actorQuerys.deleteActor(id);
                output.setText("Ator apagado com sucesso!");
            } catch (Exception ex) {
                output.setText("Erro: " + ex.getMessage());
            }
        }

        private void addDirector() {
            try {
                int id = Integer.parseInt(directorId.getText());
                String name = directorName.getText();

                DirectorQuerys.addDirector(id, name);
                output.setText("Diretor adicionado com sucesso!");

            } catch (Exception ex) {
                output.setText("Erro: " + ex.getMessage());
            }
        }

        private void deleteDirector() {
            try {
                int id = Integer.parseInt(directorId.getText());
                DirectorQuerys.deleteDirector(id);
                output.setText("Diretor apagado com sucesso!");
            } catch (Exception ex) {
                output.setText("Erro: " + ex.getMessage());
            }
        }
    }
}
