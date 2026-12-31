<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Félicitations !</title>
</head>
<body>
<main>
    <h1>Félicitations !</h1>
    <p>Vous avez trouvé le nombre mystérieux.</p>
    <p>Tentatives : ${requestScope.tentatives} sur ${requestScope.tentativesMax}.</p>
</main>
</body>
</html>
