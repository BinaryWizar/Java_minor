<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<% String img=request.getParameter("img"); String imagepath="" ; String description="" ; String characterName="" ;
		if("1".equals(img)){ characterName="Tyson Granger" ;
		imagepath="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSoV4mcUgHlJgvD9MYBlQJhGgLTEGmY01faDQ&s" ;
		description="Tyson Granger is a fearless and determined Blader. <br>"
		+ "His Beyblade Dragoon symbolizes speed, freedom, and overwhelming power. <br>"
		+ "Together, they dominate battles through perfect synchronization." ; } if("2".equals(img)){
		characterName="Kai Hiwatari" ;
		imagepath="https://i.pinimg.com/736x/00/74/c1/0074c17fd017379da3dee82130a4e9a1.jpg" ;
		description="Kai Hiwatari is a calm, disciplined, and highly strategic Blader known for his intense focus and ruthless determination. <br>"
		+ "Unlike emotional fighters, Kai relies on control, precision, and mental strength to dominate battles. <br>"
		+ "His silence and cold attitude hide an unbreakable will to become stronger with every fight." ; }
		if("3".equals(img)){ characterName="Daichi Sumeragi" ;
		imagepath="https://i.pinimg.com/474x/35/a4/15/35a415eef2914a9698ae7b09e57262bc.jpg" ;
		description="Daichi Sumeragi is an energetic, loud, and fiercely competitive Blader known for his reckless fighting style and endless enthusiasm.<br>"
		+ "He relies more on raw instinct and aggression than careful planning, often charging into battles without fear. "
		+ "Though impulsive, Daichi's passion and refusal to back down make him a dangerous and unpredictable opponent."
		; } if("4".equals(img)){ characterName="Ray Kon" ;
		imagepath="https://i.pinimg.com/236x/61/48/77/6148776d9106bc07462af58d950cad99.jpg" ;
		description="Ray Kon is a calm, balanced, and highly skilled Blader known for his quiet confidence and disciplined fighting style. "
		+ "He combines strength with technique, relying on focus, agility, and inner balance rather than aggression or emotion.<br>"
		+ "Ray's Beyblade, Driger, represents speed, agility, and silent power." ; } %>
		<!DOCTYPE html>
		<html lang="en">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>
				<%= characterName %> - Beyblade Character
			</title>
			<link rel="stylesheet" href="desc.css">
		</head>

		<body>
			<div class="container">
				<a href="clickableimage.jsp" class="back-button">Back to Gallery</a>

				<div class="character-card">
					<div class="image-section">
						<img src="<%= imagepath %>" alt="<%= characterName %>" class="character-image">
					</div>

					<div class="content-section">
						<h1 class="character-title">
							<%= characterName %>
						</h1>
						<p class="character-description">
							<%= description %>
						</p>

						<div class="actions">
							<a href="clickableimage.jsp" class="btn">← Back to Gallery</a>
						</div>
					</div>
				</div>
			</div>
		</body>

		</html>