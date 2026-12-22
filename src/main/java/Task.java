import java.time.LocalDate;

public class Task {
        private static long counter;
        private long id;
        private String name;
        private boolean status = false;
        private String descripiton;

        private int priority;
        private LocalDate deadline;


        public Task(String name) {
            id = ++counter;
            this.name = name;
        }
        
        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
        
        public boolean getStatus() {
            return status;
        }
        
        public void setStatus(boolean status) {
            this.status = status;
        }

        public String getDescription() {
            return descripiton;
        }

        public void setDescription(String description) {
            this.descripiton = description;
        }

        public int getPriority() {
            return  priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDeadline() {
            return deadline;
        }

        public void setDeadline(LocalDate deadline) {
            this.deadline = deadline;
        }
    }
