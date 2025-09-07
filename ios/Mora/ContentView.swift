//
//  ContentView.swift
//  Mora
//
//  Created by Prateek Alakh on 2025-09-06.
//

import SwiftUI

struct Bubble: Identifiable {
    let id = UUID()
    var x: CGFloat
    var y: CGFloat
    var isVisible: Bool = true
    var scale: CGFloat = 1.0
    var opacity: Double = 1.0
}

struct ContentView: View {
    @State private var bubbles: [Bubble] = [
        Bubble(x: 100, y: 200)
    ]

    let bubbleSize: CGFloat = 80

    var body: some View {
        GeometryReader { geo in
            ZStack(alignment: .topLeading) {
                Color.black.edgesIgnoringSafeArea(.all) // empty background

                ForEach($bubbles) { $bubble in
                    if bubble.isVisible {
                        Image("bubble")
                            .resizable()
                            .frame(width: bubbleSize, height: bubbleSize)
                            // apply scale & opacity BEFORE offset/position to keep it in-place
                            .scaleEffect(bubble.scale, anchor: .center)
                            .opacity(bubble.opacity)
                            .offset(x: bubble.x, y: bubble.y)
                            .onTapGesture {
                                // animate only this bubble's properties
                                withAnimation(.easeIn(duration: 0.28)) {
                                    // use a tiny non-zero scale (0.01) or 0.0 — both work,
                                    // non-zero sometimes avoids odd layout edge-cases
                                    bubble.scale = 0.01
                                    bubble.opacity = 0
                                }

                                // respawn after animation finished
                                DispatchQueue.main.asyncAfter(deadline: .now() + 0.35) {
                                    bubble.isVisible = false
                                    bubble.scale = 1
                                    bubble.opacity = 1

                                    // random top-left coords keeping bubble inside screen
                                    bubble.x = CGFloat.random(in: 0...(geo.size.width - bubbleSize))
                                    bubble.y = CGFloat.random(in: 0...(geo.size.height - bubbleSize))
                                    bubble.isVisible = true
                                }
                            }
                    }
                }
            }
            .frame(width: geo.size.width, height: geo.size.height)
        }
    }
}
