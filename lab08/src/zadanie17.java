//public void saveUser(User user) throws UserSaveException{
//    if (user == null) {
//        throw new IllegalArgumentException("Obiekt User nie może być null.");
//    }
//    if (user.getName() == null || user.getName().isBlank()) {
//        throw new IllegalArgumentException("Imię użytkownika nie może być puste.");
//    }
//    try {
//        database.save(user);
//    } catch (IOException e) {
//        throw new UserSaveException("Nie udało się zapisać użytkownika w bazie: " + user.getName(), e);
//    }
//}