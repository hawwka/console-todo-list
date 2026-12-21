public class Task {

        public Task(String name) {
            this.name = name;
        }

        private String name;
        private boolean isComplete = false;

        public String getName() {
            return name;
        }

        public boolean isComplete() {
            return isComplete;
        }

        public void MarkComplete() {
            isComplete = true;
        }
    }
