<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Le nombre mystérieux</title>
</head>
<body>
<main>
    <h1>Le nombre mystérieux</h1>
    <p>Devinez le nombre secret entre 1 et 100.</p>
    <p role="status">${requestScope.message}</p>
    <form method="post" action="${requestScope.actionJeu}">
        <label for="proposition">Votre proposition :</label>
        <input id="proposition" name="proposition" type="number" min="1" max="100" step="1" required>
        <button type="submit">Envoyer</button>
    </form>
    <p>Tentatives : ${requestScope.tentatives} sur ${requestScope.tentativesMax}.</p>
</main>
</body>
</html>
