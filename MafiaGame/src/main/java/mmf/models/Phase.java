package mmf.models;

public enum Phase {
    BLIND_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = BLIND_NIGHT;
        }
    },
    BLIND_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FIRST_DAY;
        }
    },
    FIRST_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FIRST_NIGHT;
        }
    },
    SECOND_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = SECOND_NIGHT;
        }
    },
    THIRD_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = THIRD_NIGHT;
        }
    },
    FOURTH_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FOURTH_NIGHT;
        }
    },
    FIFTH_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FIFTH_NIGHT;
        }
    },
    SIXTH_DAY {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = SIXTH_NIGHT;
        }
    },
    FIRST_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = SECOND_DAY;
        }
    },
    SECOND_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = THIRD_DAY;
        }
    },
    THIRD_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FOURTH_DAY;
        }
    },
    FOURTH_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = FIFTH_DAY;
        }
    },
    FIFTH_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            nextPhase = SIXTH_DAY;
        }
    },
    SIXTH_NIGHT {
        @Override
        public void start() {

        }

        @Override
        public void goToNextPhase() {
            throw new RuntimeException("Game Over!");
        }
    };

    private static Phase nextPhase;

    public abstract void start();

    public abstract void goToNextPhase();
}
