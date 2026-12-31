<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Partie terminée</title>
</head>
<body>
<main>
    <h1>Partie terminée</h1>
    <p>Vous avez atteint la limite de tentatives sans trouver le nombre mystérieux.</p>
    <p>Tentatives : ${requestScope.tentatives} sur ${requestScope.tentativesMax}.</p>
</main>
</body>
</html>
