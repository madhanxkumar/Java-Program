interface AppConfig {
       static interface Logger {
        void log(String msg);
    }

      static class ConsoleLogger implements Logger {
        public void log(String msg) {
            System.out.println("Interface nested static output: " + msg);
        }
    }
}

class NestedStaticInterface {
    public static void main(String[] args) {
        AppConfig.Logger logger = new AppConfig.ConsoleLogger();
        logger.log("System started");
    }
}
